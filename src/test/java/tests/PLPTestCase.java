package tests;

import pageObjects.PLP;
import org.testng.Assert;
import org.testng.annotations.Test;

import testData.Constant;

public class PLPTestCase extends BaseClass{

    @Test(priority = 1,description="TC:1 - Search Galaxy", enabled=true)
    public void searchGalaxy() throws InterruptedException {
        PLP PLP = new PLP(getDriver());
        enterText(PLP.getSearchTextBox(), Constant.GALAXY_PRODUCT);
        click(PLP.getSearchButton());
        String title = getText(PLP.getProductTitles().get(0));
        String price = getText(PLP.getProductPrices().get(0));
        System.out.println("Galaxy Product: " + title + " | Price: " + price);

        if (!PLP.getAddToCartButtons().isEmpty()) {
            click(PLP.getAddToCartButtons().get(0));
        }
        Thread.sleep(3000);
        String count = PLP.getCartCount().getText();
//        Thread.sleep(2000);
        Assert.assertEquals(count, "1", "Cart count mismatch for Galaxy!");
    }

    @Test(priority = 2, description="TC:2 - Search Iphone", enabled=true)
    public void searchIphone() throws InterruptedException {

        PLP PLP = new PLP(getDriver());
        enterText(PLP.getSearchTextBox(), Constant.IPHONE_PRODUCT);
        click(PLP.getSearchButton());

        String title = getText(PLP.getProductTitles().get(0));
        String price = getText(PLP.getProductPrices().get(0));
        System.out.println("iPhone Product: " + title + " | Price: " + price);

        if (!PLP.getAddToCartButtons().isEmpty()) {
            click(PLP.getAddToCartButtons().get(0));
        }
        Thread.sleep(3000);
        String count = PLP.getCartCount().getText();
//        Thread.sleep(2000);
        Assert.assertEquals(count, "1", "Cart count mismatch for iPhone!");
    }

}
