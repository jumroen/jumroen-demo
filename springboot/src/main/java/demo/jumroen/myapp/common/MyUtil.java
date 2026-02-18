package demo.jumroen.myapp.common;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MyUtil {

	/**
	 * Format date in Thai format: dd/MM/yyyy
	 * Example: 15/01/2025
	 */
	public static String formatDate(Date date) {
	    if (date == null) {
	        return "";
	    }
	    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", new Locale("th", "TH"));
	    return sdf.format(date);
	}

	/**
	 * Format date with time: dd/MM/yyyy HH:mm
	 * Example: 15/01/2025 14:30
	 */
	public static String formatDateTime(Date date) {
	    if (date == null) {
	        return "";
	    }
	    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm", new Locale("th", "TH"));
	    return sdf.format(date);
	}

	/**
	 * Format date in DD.MM.YY format (matches Utility.formatDate_DDsMMsYY)
	 * Example: 15.01.25
	 */
	public static String formatDate_DDsMMsYY(Date date) {
	    if (date == null) {
	        return "";
	    }
	    SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yy", new Locale("th", "TH"));
	    return sdf.format(date);
	}

	/**
	 * Format date in YYYY-MM-DD format
	 * Example: 2025-01-15
	 */
	public static String formatDate_YYYY_MM_DD(Date date) {
	    if (date == null) {
	        return "";
	    }
	    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
	    return sdf.format(date);
	}

	/**
	 * Format number with 2 decimal places
	 * Example: 1234.56 → "1,234.56"
	 */
	public static String formatNumber(double number) {
	    DecimalFormat df = new DecimalFormat("#,##0.00");
	    return df.format(number);
	}

	/**
	 * Convert number to Thai words (Thai Baht Text)
	 * Example: 1234.56 → "หนึ่งพันสองร้อยสามสิบสี่บาทห้าสิบหกสตางค์"
	 * 
	 * This is a simplified implementation. For production, you may want to use
	 * a dedicated Thai number-to-text library like ThaiBahtText or similar.
	 */
	public static String spellNumber(double amount) {
	    if (amount == 0) {
	        return "ศูนย์บาทถ้วน";
	    }
	
	    try {
	        // Split into baht and satang
	        long baht = (long) amount;
	        long satang = Math.round((amount - baht) * 100);
	
	        StringBuilder result = new StringBuilder();
	
	        // Convert baht
	        if (baht > 0) {
	            result.append(convertToThaiText(baht));
	            result.append("บาท");
	        } else {
	            result.append("ศูนย์บาท");
	        }
	
	        // Convert satang
	        if (satang > 0) {
	            result.append(convertToThaiText(satang));
	            result.append("สตางค์");
	        } else {
	            result.append("ถ้วน");
	        }
	
	        return result.toString();
	    } catch (Exception e) {
	        System.err.println("Error spelling number: " + e.getMessage());
	        return formatNumber(amount) + " บาท";
	    }
	}

	/**
	 * Convert integer to Thai text
	 * Helper method for spellNumber()
	 */
	private static String convertToThaiText(long number) {
	    if (number == 0) {
	        return "ศูนย์";
	    }
	
	    String[] ones = {"", "หนึ่ง", "สอง", "สาม", "สี่", "ห้า", "หก", "เจ็ด", "แปด", "เก้า"};
	    String[] tens = {"", "สิบ", "ยี่สิบ", "สามสิบ", "สี่สิบ", "ห้าสิบ", "หกสิบ", "เจ็ดสิบ", "แปดสิบ", "เก้าสิบ"};
	    String[] places = {"", "สิบ", "ร้อย", "พัน", "หมื่น", "แสน", "ล้าน"};
	
	    StringBuilder result = new StringBuilder();
	    String numStr = String.valueOf(number);
	    int len = numStr.length();
	
	    for (int i = 0; i < len; i++) {
	        int digit = Character.getNumericValue(numStr.charAt(i));
	        int position = len - i - 1;
	
	        if (digit == 0) {
	            continue;
	        }
	
	        // Special cases
	        if (position == 1 && digit == 1) {
	            // 10-19: use "สิบ" instead of "หนึ่งสิบ"
	            result.append("สิบ");
	        } else if (position == 1 && digit == 2) {
	            // 20-29: use "ยี่สิบ" instead of "สองสิบ"
	            result.append("ยี่สิบ");
	        } else if (position == 0 && digit == 1 && len > 1) {
	            // Units position with 1: use "เอ็ด" if not alone
	            result.append("เอ็ด");
	        } else {
	            result.append(ones[digit]);
	            if (position > 0) {
	                result.append(places[position]);
	            }
	        }
	    }
	
	    return result.toString();
	}

}
