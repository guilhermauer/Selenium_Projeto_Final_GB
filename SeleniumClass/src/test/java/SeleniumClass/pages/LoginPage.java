package SeleniumClass.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    
    public WebDriver driver;

    //Buscando o campo de Usuario
    @FindBy(id = "login-username")
    public WebElement campoUser;

    //Buscando o campo de Senha
    @FindBy(id = "login-password")
    public WebElement campoSenha;

    //Buscando o botão para Entrar
    @FindBy(id = "login-submit")
    public WebElement botaoEntrar;

    public LoginPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    //Informações que são enviadas para os campos para o login
    public void realizarLogin(String user, String senha){
        campoUser.sendKeys(user);//preenchimento do campo de usuário
        campoSenha.sendKeys(senha);//preenchimento do campo de senha
        botaoEntrar.click();//clicar no botão de entrar
    }

    //Limpando os campos de usuário e senha da tela de Login
    public void limparCamposLogin(){
        campoUser.clear();//Limpando o campo de usuário
        campoSenha.clear();//Limpando o campo de senha
    }

}
