package SeleniumClass;

import org.junit.Test;
import org.openqa.selenium.By;

import SeleniumClass.pages.LoginPage;
import SeleniumClass.pages.baseTest;
import org.junit.Assert;

public class testarLogin extends baseTest{
    
    private LoginPage loginPage;

    //Validando um Login com Sucesso, enviando as credenciais corretas
    @Test
    public void validarLoginSucesso(){
        loginPage = new LoginPage(driver);
        
        //Credenciais corretas user = admin e senha = 123456
        loginPage.realizarLogin("admin", "123456");

        //Validar se após o login com sucesso não é mais apresentado o deslogado
        String mensagem = driver.findElement(By.id("user-status")).getText();
        Assert.assertNotEquals("🔒 Deslogado", mensagem);
    }

    //Validando um Login com credenciais incorretas
    @Test
    public void validarLoginCredenciaisIncorretas(){
        loginPage = new LoginPage(driver);
    
        //Credencial incorreta de user = admin2 e senha correta = 123456
        loginPage.realizarLogin("admin2", "123456");

        //Validar se apresentou a mensagem de erro após o login com credencial incorreta no user
        Assert.assertTrue(driver.findElement(By.id("login-error")).isDisplayed());

        //limpando os campos de user e senha
        loginPage.limparCamposLogin();

        //Credencial correta de user = admin e senha incorreta = 123455
        loginPage.realizarLogin("admin", "12345");

        //Validar se apresentou a mensagem de erro após o login com credencial incorreta no user
        Assert.assertTrue(driver.findElement(By.id("login-error")).isDisplayed());
    }

    //Validando login com campos em branco
    @Test
    public void validarLoginCamposEmBranco(){
        loginPage = new LoginPage(driver);
    
        //Credencial incorreta de user = admin2 e senha correta = 123456
        loginPage.realizarLogin("", "");

        //Validar se apresentou a mensagem de erro após o login com credencial incorreta no user
        Assert.assertTrue(driver.findElement(By.id("login-error")).isDisplayed());
    }
}
