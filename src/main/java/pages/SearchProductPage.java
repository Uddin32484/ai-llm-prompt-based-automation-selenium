package pages;

import llmsetup.SelfHealingLocator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

public class SearchProduct extends BasePage{
    protected SearchProduct(WebDriver driver, WebDriverWait wait, SelfHealingLocator healer) {
        super(driver, wait, healer);
    }
   final  By searchBox = By.cssSelector("[id*='search_query_top'][placeholder*='Search']");
    final By countProducts = By.xpath("//*[@id='left_column']//ul//li");
    final By submitSearch = By.name("submit_search");
    int proCount =0;


    public int searchForProduct(String product){

        healer.find("Search Box", List.of(searchBox)).sendKeys(product);
        healer.find("Submit Search", List.of(submitSearch)).click();
        return proCount = healer.finds("Count Products", List.of(countProducts)).size();
    }


}
