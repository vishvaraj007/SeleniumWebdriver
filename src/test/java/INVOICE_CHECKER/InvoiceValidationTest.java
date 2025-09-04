/*
 * package INVOICE_CHECKER;
 * 
 * import java.util.List; import java.util.Map;
 * 
 * import org.testng.annotations.Test;
 * 
 * import com.aventstack.extentreports.util.Assert;
 * 
 * public class InvoiceValidationTest {
 * 
 * @Test public void validateInvoices() { // Path to your Excel file String
 * filePath = "Invoices.xlsx"; // or "Reports/Invoices.xlsx" if it's in a
 * subfolder
 * 
 * // Read data from Excel List<Map<String, String>> invoices =
 * ExcelReader.readExcelData(filePath);
 * 
 * for (Map<String, String> invoice : invoices) { String tin =
 * invoice.get("TIN"); String brn = invoice.get("BRN"); String name =
 * invoice.get("Name");
 * 
 * // Validate TIN Assert.assertTrue(ValidationUtils.isValidTIN(tin),
 * "Invalid TIN: " + tin);
 * 
 * // Validate BRN Assert.assertTrue(ValidationUtils.isValidBRN(brn),
 * "Invalid BRN: " + brn);
 * 
 * // Validate Name Assert.assertTrue(ValidationUtils.isValidName(name),
 * "Invalid Name: " + name); } } }
 */