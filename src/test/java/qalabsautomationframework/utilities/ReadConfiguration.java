package qalabsautomationframework.utilities;

import java.io.FileInputStream;
import java.io.IOException;

import java.util.Properties;

public class ReadConfiguration {

	String path = "C:\\Users\\Pc\\Desktop\\CRM\\qalabsautomationframework\\configuration\\config.properties";
	Properties pro;
	public ReadConfiguration()  {
		try {
			FileInputStream fn = new FileInputStream(path);
			pro = new Properties();
			pro.load(fn);
		} catch (IOException e) {
			e.printStackTrace();
		}
	        
	}
	
	public String getBrowser() {
		String bro = pro.getProperty("browser");
		if(bro != null) {
			return bro;
		}else {
			throw new RuntimeException("Browser not found");
		}
	}
	 
	public String getUrl() {
		String u = pro.getProperty("url");
		if(u != null) {
			return u;
		}else {
			throw new RuntimeException("url not found");
		}
	}
	
	public String getUsername() {
		String user = pro.getProperty("username");
		if(user != null) {
			return user;
		}else {
			throw new RuntimeException("username not found");
		}
	}
	
	public String getPassword() {
		String pass = pro.getProperty("password");
		if(pass != null) {
			return pass;
		}else {
			throw new RuntimeException("password not found");
		}
	}
	
	public String getsalutation() {
		String sl = pro.getProperty("salutation");
		if(sl != null) {
			return sl;
		}else {
			throw new RuntimeException("salutation not found");
		}
	}
	
	
	public String getfirstName() {
		String fname = pro.getProperty("firstName");
		if(fname != null) {
			return fname;
		}else {
			throw new RuntimeException("firstName not found");
		}
	}
	
	public String getlastName() {
		String lname = pro.getProperty("lastName");
		if(lname != null) {
			return lname;
		}else {
			throw new RuntimeException("lastName not found");
		}
	}
	
	public String getphoneWork() {
		String pwork = pro.getProperty("phoneWork");
		if(pwork != null) {
			return pwork;
		}else {
			throw new RuntimeException("phoneWork not found");
		}
	}
	
	public String getphoneMobile() {
		String pmobile = pro.getProperty("phoneMobile");
		if(pmobile != null) {
			return pmobile;
		}else {
			throw new RuntimeException("phoneMobile not found");
		}
	}
	
	public String gettitle() {
		String tl = pro.getProperty("title");
		if(tl != null) {
			return tl;
		}else {
			throw new RuntimeException("title not found");
		}
	}
	
	public String getdepartment() {
		String dpt = pro.getProperty("department");
		if(dpt != null) {
			return dpt;
		}else {
			throw new RuntimeException("department not found");
		}
	}
	
	public String getphoneFax() {
		String pf = pro.getProperty("phoneFax");
		if(pf != null) {
			return pf;
		}else {
			throw new RuntimeException("phoneFax not found");
		}
	}
	
	public String getaccountName() {
		String acc = pro.getProperty("accountName");
		if(acc != null) {
			return acc;
		}else {
			throw new RuntimeException("accountName not found");
		}
	}
	
	public String getwebsite() {
		String wb = pro.getProperty("website");
		if(wb != null) {
			return wb;
		}else {
			throw new RuntimeException("website not found");
		}
	}
	
	public String getprimaryAddress() {
		String pa = pro.getProperty("primaryAddress");
		if(pa != null) {
			return pa;
		}else {
			throw new RuntimeException("primaryAddress not found");
		}
	}
	
	public String getprimaryCity() {
		String pc = pro.getProperty("primaryCity");
		if(pc != null) {
			return pc;
		}else {
			throw new RuntimeException("primaryCity not found");
		}
	}
	
	public String getprimaryState() {
		String ps = pro.getProperty("primaryState");
		if(ps != null) {
			return ps;
		}else {
			throw new RuntimeException("primaryState not found");
		}
	}
	
	public String getprimaryZip() {
		String pz = pro.getProperty("primaryZip");
		if(pz != null) {
			return pz;
		}else {
			throw new RuntimeException("primaryZip not found");
		}
	}
	
	public String getprimaryCountry() {
		String pct = pro.getProperty("primaryCountry");
		if(pct != null) {
			return pct;
		}else {
			throw new RuntimeException("primaryCountry not found");
		}
	}
	
	public String getemail() {
		String em = pro.getProperty("email");
		if(em != null) {
			return em;
		}else {
			throw new RuntimeException("email not found");
		}
	}
	
	public String getdescription() {
		String dc = pro.getProperty("description");
		if(dc != null) {
			return dc;
		}else {
			throw new RuntimeException("description not found");
		}
	}
	
	public String getstatus() {
		String st = pro.getProperty("status");
		if(st != null) {
			return st;
		}else {
			throw new RuntimeException("status not found");
		}
	}
	
	public String getleadSource() {
		String ls = pro.getProperty("leadSource");
		if(ls != null) {
			return ls;
		}else {
			throw new RuntimeException("leadSource not found");
		}
	}
	
	public String getstatusDescription() {
		String sd = pro.getProperty("statusDescription");
		if(sd != null) {
			return sd;
		}else {
			throw new RuntimeException("statusDescription not found");
		}
	}
	
	public String getleadSourceDescription() {
		String lsd = pro.getProperty("leadSourceDescription");
		if(lsd != null) {
			return lsd;
		}else {
			throw new RuntimeException("leadSourceDescription not found");
		}
	}
	
	public String getopportunityAmt() {
		String amt = pro.getProperty("opportunityAmt");
		if(amt != null) {
			return amt;
		}else {
			throw new RuntimeException("Amount not found");
		}
	}
	
	public String getreferredBy() {
		String rf = pro.getProperty("referredBy");
		if(rf != null) {
			return rf;
		}else {
			throw new RuntimeException("Reference not found");
		}
	}

}
