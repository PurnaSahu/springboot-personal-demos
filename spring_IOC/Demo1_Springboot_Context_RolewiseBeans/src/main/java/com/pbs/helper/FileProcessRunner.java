package com.pbs.helper;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import com.pbs.bussiness.bean.Employee;

@Order(4)
@Component
@Profile("test")
public class FileProcessRunner implements ApplicationRunner {

	// this consolType unicode which we passed not working on Eclipse IDE
	public static enum ConsoleType{
		BOLD("\\033[1m"),
		TEXT("\\033[0m");
		
		private final String charCode;
		
		ConsoleType(String charCode){
			this.charCode=charCode;
		}
		
		public String getCharCode() {
			return charCode;
		}
	}
	
	/* 
	 * java -jar Demo1_Springboot_Context_RolewiseBeans-0.0.1-SNAPSHOT.jar --mode=init --loadCache=true EmployeeData.txt EmployeeInfo.xlsx
	   mvn clean package -> to build fresh .jar file
	   go to taget folder then run the cmd
	*/
	
	
	@Override
	public void run(ApplicationArguments args) throws Exception {
		
		// ---- OPTION ARGUMENTS ----
		if (args.containsOption("mode")) {
			String mode = args.getOptionValues("mode").get(0);
			System.out.println("Mode: " + mode);
			if (mode.startsWith("init")){
				initialize();
			}
		}
		
		// ---- another OPTION ARGUMENTS ----
		if (args.containsOption("loadCache")) {
			//we may fetch data from external sources & feed the cache for quick processing/response generation
            System.out.println("Cache loading enabled");
            loadCache();
        }
		
		
		// ---- NON-OPTION ARGUMENTS ----
        System.out.println("fetching file names from input at runtime to process after application boot & before application "
        		+ "starts processing incomming requests.");
        List<String> fileNames = args.getNonOptionArgs();
        for (String file : fileNames) {
            System.out.println(" - " + file);
            
            if(file.endsWith(".txt")) {
            	processTextFile(file);
            }
//            else if(file.endsWith(".excel")) {
//            	processExcelFile(file);
//            }
            else {
            	System.out.println("Unsupported file type: " + file);
            }
        }
        
        // irrespective of input arguments, it will get executed
        processExcelFile();
	}

	/*
	 * This block of code has nothing to do with input arguments, it will automatically read the classpath file after application boot.
	 */
	private void processExcelFile() {
		String file="EmployeeInfo.xlsx";
		/*
		 * Works in IDE, Works in JAR, Works in Docker / Cloud
		 */
		InputStream is = getClass().getClassLoader().getResourceAsStream(file);
		/*
		 * But we can read ClassPath data springway as well;
		 	
		 	Resource resource = resourceLoader.getResource("classpath:EmployeeInfo.xlsx");
				try (InputStream is = resource.getInputStream()) {
				    Workbook workbook = new XSSFWorkbook(is);
				}
			OR
				@Value("classpath:EmployeeInfo.xlsx")
				private Resource resource;

		 */
		/*
		 * In above, we can have 2 scenarios;
		 * a. Read file from ClassPath;
		 * 	Its always better to use InputStream for reading data from ClassPath.
		 *  Classpath is NOT a physical path like D:/files/...
		 *  
		 *  classPath is like;
		 *  	src/main/resources/employees.xlsx
		 *  	at runtime it becomes -> target/classes/employees.xlsx
		 *  	but when packaged as a jar file its in -> app.jar
 															└── BOOT-INF/classes/employees.xlsx
		 * b. Read file from external locations/Disk
		 * 		The above approach works;
		 * 		Works if file exists on disk, Fails if file is inside JAR (classpath)
		 *  FileInputStream works only for physical files on disk.
		 *  
		 *  String filePath = "D:/files/employees.xlsx";
		 *  try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {}
		 */
		if(is==null)
			throw new RuntimeException("excel File not found in the classpath");
		
		try(Workbook wb = new XSSFWorkbook(is)){
			
			//there can be multiple sheets in an excel file, we fetching the 1st sheet data.
			Sheet s1 = wb.getSheetAt(0);
			
			//fetch the 1st line from that sheet, means HEADER row
			//if there is no sheet available, then this error: Cannot invoke "org.apache.poi.ss.usermodel.Row.iterator()" because "r1" is null
			Row r1 = s1.getRow(0);
			System.out.println("\n");
			for(Cell cellData : r1) {
				System.out.print(cellData.getStringCellValue()+"\t");
			}
			System.out.println("========================================\n");
			
			//print the data rows, after header printed(we are skipping the row-0, as header already printed)
			int numOfRows = s1.getLastRowNum();
			List<Employee> emps = new ArrayList<Employee>();
			for (int i = 1; i <= numOfRows; i++) {

				Row r = s1.getRow(i);
				Employee emp = new Employee();
				emp.setEmployeeId((int) r.getCell(1).getNumericCellValue());
				emp.setEmployeeName(r.getCell(0).getStringCellValue());
				emp.setDepartmentCode((int) r.getCell(3).getNumericCellValue());
				emp.setSalary(r.getCell(2).getNumericCellValue());

				emps.add(emp);
			}
			/*
			for(int i=1; i<=numOfRows; i++) {
				
				Row r = s1.getRow(i);
				//System.out.println(r.getCell(0).getCellType());;
				Employee e = new Employee();
				
				for(Cell c : r) {
					//cellType() -> returns CallType Enum class
					Object cellValue = getCellValueAsObject(c);
					
					if(cellValue instanceof String) {
						System.out.println((String)cellValue);
						e.setEmployeeName((String)cellValue);
					}
					else if(cellValue instanceof Integer) {
						System.out.println(cellValue);
						boolean flag=true;
						if(flag) {
							e.setEmployeeId((Integer) cellValue);
							flag=false;
						}else {
							e.setDepartmentCode((Integer) cellValue);
							flag=true;
						}
					}
					else if(cellValue instanceof Double) {
						System.out.println((double)cellValue);
						e.setSalary((double)cellValue);
					}
					
				}
				emps.add(e);
				*/
			System.out.println(emps);
		}catch (Exception e) {
			System.out.println(e.getLocalizedMessage());
		}
	}
	
	Object getCellValueAsObject(Cell c){
		switch(c.getCellType()) {
			case STRING:
			{
					return c.getStringCellValue();
			}
			case NUMERIC:
				return c.getNumericCellValue();
			case BOOLEAN:
				return c.getBooleanCellValue();
			case FORMULA:
				return c.getCellFormula();
			case BLANK:
				return null;
			default:
				return "unsupported data";
		}
	}

	private void processTextFile(String file) {
		
		List<Employee> emps = new ArrayList<Employee>();
		System.out.println("filename is: "+file+".txt");
		InputStream is = getClass().getClassLoader().getResourceAsStream(file);
		
		if (is == null) {
            throw new RuntimeException("File not found in classpath");
        }
		
		try(BufferedReader br = new BufferedReader(new InputStreamReader(is))){
			String line;
			boolean headerFlag = true;
			
			while((line = br.readLine())!=null) {
				
				String[] tokens = line.split("\\|");
				
				//print the header only once then change the flag
				if(headerFlag) {
					//System.out.println(ConsoleType.BOLD.getCharCode()+String.join(" | ", tokens)+ConsoleType.TEXT.getCharCode());
					System.out.println("==================================================");
					System.out.println(String.join(" | ", tokens));
					System.out.println("==================================================");
					headerFlag=false;
					continue;
				}
				
				//print the texts only from 2nd iteration onwards, for every line, a new object will be created & initialized
				Employee emp = new Employee(
						tokens[0],
						Integer.parseInt(tokens[1]),
						Double.parseDouble(tokens[2]),
						Integer.parseInt(tokens[3])
						);
				
				//immediately add it in the List, before new entry comes.
				emps.add(emp);
			}
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
		System.out.println(emps);
	}

	private void loadCache() {
		// TODO Auto-generated method stub
		System.out.println("loading the cache before application starts taking requests...");
	}

	private void initialize() {
		// TODO Auto-generated method stub
		System.out.println("Initializing the properties...");
	}

	

}
