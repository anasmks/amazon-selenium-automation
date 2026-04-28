package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class PLP {
    WebDriver driver;
    public PLP(WebDriver driver)
    {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(how = How.CSS, using = "[id='twotabsearchtextbox']")
    private WebElement searchTextBox;
    public WebElement getSearchTextBox() {return searchTextBox;
    }
    @FindBy(how = How.ID, using = "nav-search-submit-button")
    private WebElement searchButton;
    public WebElement getSearchButton() { return searchButton;
    }
    @FindBy(how = How.CSS, using = "[data-cy='title-recipe'] a h2 span")
    private List<WebElement> productTitles;
    public List<WebElement> getProductTitles() {return productTitles;
    }
    @FindBy(how = How.CSS, using = "[data-cy='price-recipe'] span[data-a-size='xl']")
    private List<WebElement> productPrices;
    public List<WebElement> getProductPrices() { return productPrices;
    }
    @FindBy(how = How.CSS, using = "[name='submit.addToCart']")
    private List<WebElement> addToCartButtons;
    public List<WebElement> getAddToCartButtons() {return addToCartButtons;
    }
    @FindBy(how = How.CSS, using = "[id='nav-cart'] div span[id='nav-cart-count']")
    private WebElement cartCount;

    public WebElement getCartCount() {
        return cartCount;
    }



}
