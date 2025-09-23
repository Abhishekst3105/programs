package exception;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class exception {


	    public static void main(String[] args) {
	        try {
	            int result = 10 / 0;
	        } catch (Exception e) {
	    
	            exportExceptionToFile(e);
	        }
	    }

	    public static void exportExceptionToFile(Exception e) {
	        try (PrintWriter pw = new PrintWriter(new FileWriter("exception_log.txt", true))) {
	            pw.println("Exception occurred: " + e.toString());
	            e.printStackTrace(pw);  
	            pw.println("---- End of Exception ----\n");
	        } catch (IOException ioEx) {
	            ioEx.printStackTrace(); 
	        }
	    }
	}

}
