package com.qa.PlayWrightFactory;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class PlaywrightFactory {

		
		Playwright playwright;
		Browser browser;
		BrowserContext browserconext;
		Page page;
		Properties prop;
		
		private static ThreadLocal<Browser> tlbrowser = new ThreadLocal<>();
		private static ThreadLocal<BrowserContext> tlbrowserContext = new ThreadLocal<>();
		private static ThreadLocal<Page> tlpage = new ThreadLocal<>();
		private static ThreadLocal <Playwright> tlplaywright = new ThreadLocal<>();
		
		
		public Browser getBroswer() {
			
			return tlbrowser.get();
		}
		
		public BrowserContext getBroswserContext() {
			
			return tlbrowserContext.get();
		}
		
		public Page getPage() {
			
			return tlpage.get();
		}
		
		public Playwright getPlaywright() {
			
			return tlplaywright.get();
		}
		
		
		public Page initBrowser(Properties prop) {
			
			
			String browsername = prop.getProperty("browser").trim();
			System.out.println("Browser name would be: "+browsername);
			
			//playwright = Playwright.create();			
			tlplaywright.set(Playwright.create());
			
			switch(browsername.toLowerCase()) {
			
			case  "chromium":
				//browser = playwright.chromium().launch(new LaunchOptions().setHeadless(false));
				tlbrowser.set(getPlaywright().chromium().launch(new LaunchOptions().setHeadless(false)));
				break;
			
			case "FireFox":
				
				//browser = playwright.firefox().launch(new LaunchOptions().setHeadless(false));
				tlbrowser.set(getPlaywright().firefox().launch(new LaunchOptions().setHeadless(false)));
				break;
				
			case "webkit":
			
			//browser = playwright.webkit().launch(new LaunchOptions().setHeadless(false));
			tlbrowser.set(getPlaywright().firefox().launch(new LaunchOptions().setHeadless(false)));
			break;
			
		default:
			System.out.println("choose the right browser:");
			break;
			}
			
		
			tlbrowserContext.set(getBroswer().newContext());
			tlpage.set(getBroswserContext().newPage());
			getPage().navigate(prop.getProperty("url").trim());
		return getPage();
		
	}
		
	public Properties init_prop() {
			
			try {
				FileInputStream ip = new FileInputStream("./src/test/resource/Config/config.properties");
				prop = new Properties();
				prop.load(ip);
				
				
			} catch (FileNotFoundException e) {
				e.printStackTrace();
			} catch (IOException e) {
				e.printStackTrace();
			}
			
		return prop;
		}
	
	

}
