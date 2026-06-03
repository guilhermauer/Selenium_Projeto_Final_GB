package SeleniumClass;

import org.junit.Test;
import org.openqa.selenium.By;

import SeleniumClass.pages.HomePage;
import SeleniumClass.pages.LoginPage;
import SeleniumClass.pages.baseTest;


import org.junit.Assert;

public class testarHomePage extends baseTest{
    
    private HomePage homePage;
    private LoginPage loginPage;

    //Validar Promoção
    @Test
    public void validarPromotion(){
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);

        //realizar o login com dados corretos
        loginPage.realizarLogin("admin", "123456");

        //Clicar para ver a promoção
        homePage.botaoPromotion();

        //Validar que foi exibido o popup com a mensagem da promoção
        String mensagemPopUp = driver.switchTo().alert().getText();
        Assert.assertEquals("🎁 Promoção liberada: 20% OFF em banho completo!", mensagemPopUp);
        driver.switchTo().alert().accept();//Clicando no ok do popup

        //Validar que exibiu na tela o detalhe da promoção também
        Assert.assertTrue(driver.findElement(By.id("promotion-message")).isDisplayed());
    }

    //Validar o logoff
    @Test
    public void validarLogOffComSucesso(){
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);

        //realizar o login com dados corretos
        loginPage.realizarLogin("admin", "123456");

        //Clicar para realizar o logoff
        homePage.realizarLogoff();

        //Validar que voltou para a tela de Login e está apresentando 
        //o usuário como "Deslogado"
        String mensagemStatus = driver.findElement(By.id("user-status")).getText();
        Assert.assertEquals("🔒 Deslogado", mensagemStatus);
    }

    //Validar clicar no "Login" já estando logado
    @Test
    public void validarLoginJaLogado(){
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);

        //realizar o login com dados corretos
        loginPage.realizarLogin("admin", "123456");

        //Clicar para realizar o login
        homePage.botaoLogin();

        //Validar que apresentou uma mensagem informando que já está logado
        Assert.assertTrue(driver.findElement(By.className("info-message")).isDisplayed());
    }
}
