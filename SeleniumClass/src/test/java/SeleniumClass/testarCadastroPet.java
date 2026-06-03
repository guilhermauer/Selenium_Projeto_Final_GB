package SeleniumClass;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import SeleniumClass.pages.CadastroPetPage;
import SeleniumClass.pages.HomePage;
import SeleniumClass.pages.LoginPage;
import SeleniumClass.pages.baseTest;

import java.util.List;

import org.junit.Assert;

public class testarCadastroPet extends baseTest{

    private LoginPage loginPage;
    private HomePage homePage;
    private CadastroPetPage cadastroPetPage;

    //Validando o cadastro de um pet preenchendo todos os campos menos o upload de foto
    @Test
    public void validarCadastroPetSucessoSemUp(){
        //New driver para o loginpage, homepage e cadastro de pet
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        cadastroPetPage = new CadastroPetPage(driver);

        //realizar o login com dados corretos
        loginPage.realizarLogin("admin", "123456");

        //clicar no botão para abrir a tela de cadastro de pet (que fica dentro da homepage)
        homePage.botaoCadastroPet();

        //Dados que serão enviados para preenchimento no cadastro do Pet
        cadastroPetPage.cadastroPet("Teste", "Gui", "Cachorro", "1 Ano", "sem");

        //Validar Mensagem de Sucesso no cadastro do pet
        Assert.assertTrue(driver.findElement(By.id("pet-success")).isDisplayed());

        //Localizar a tabela com os pets cadastrados
        List<WebElement> linhas = driver.findElements(By.xpath("//table[@id=\"pets-table\"]//tbody//tr"));

        //Validar se foi incluído na linha 4 o pet "Teste" e imprimir o seu conteúdo no console
        Assert.assertTrue(linhas.get(3).getText().contains("Teste"));
        System.out.println("Linha 4: " + linhas.get(3).getText());
    }
    
    //Validando o cadastro de um pet sem inserir campos obrigatórios
    @Test
    public void validarCadastroPetSemCamposObrigatorios(){
        //New driver para o loginpage, homepage e cadastro de pet
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        cadastroPetPage = new CadastroPetPage(driver);

        //realizar o login com dados corretos
        loginPage.realizarLogin("admin", "123456");

        //clicar no botão para abrir a tela de cadastro de pet (que fica dentro da homepage)
        homePage.botaoCadastroPet();

        //Preenchimento no cadastro do Pet com o nome dele vazio que é obrigatório
        cadastroPetPage.cadastroPet("", "Gui", "Cachorro", "1 Ano", "sem");

        //Validar que foi exibido o popup com a seguinte mensagem
        String mensagemPopUp = driver.switchTo().alert().getText();
        Assert.assertEquals("⚠️ Preencha: Nome do Pet, Dono e Espécie (obrigatórios).", mensagemPopUp);
        driver.switchTo().alert().accept();//Clicando no ok do popup
    }

    //Validar o cadastro de um pet inserindo uma foto
    @Test
    public void validarCadastroPetSucessoComUp(){
        //New driver para o loginpage, homepage e cadastro de pet
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        cadastroPetPage = new CadastroPetPage(driver);

        //Localização da foto que vai ser carregada no upload de arquivo
        String fotoLocation = "C:/Users/gberilo/Downloads/dog.jpg";

        //realizar o login com dados corretos
        loginPage.realizarLogin("admin", "123456");

        //clicar no botão para abrir a tela de cadastro de pet (que fica dentro da homepage)
        homePage.botaoCadastroPet();

        //clicar no botão para upload da foto e passando a localização da foto
        cadastroPetPage.uploadFotoPet(fotoLocation);

        //Validar se o nome do arquivo foi carregado no input
        String nomeArquivo = cadastroPetPage.campoUpload();
 
        //Validar que o nome do arquivo não está vazio
        Assert.assertFalse("Nenhum arquivo escolhido", nomeArquivo.isEmpty());

        //Validar que foi carregado o arquivo certo
        Assert.assertEquals("C:\\fakepath\\dog.jpg", nomeArquivo);

        //Dados que serão enviados para preenchimento no cadastro do Pet
        cadastroPetPage.cadastroPet("Mocha", "Gui - Com Up", "Cachorro", "1 Ano", "sem");

        //Validar Mensagem de Sucesso no cadastro do pet
        Assert.assertTrue(driver.findElement(By.id("pet-success")).isDisplayed());

        //Localizar a tabela com os pets cadastrados
        List<WebElement> linhas = driver.findElements(By.xpath("//table[@id=\"pets-table\"]//tbody//tr"));

        //Validar se foi incluído na linha 4 o pet "Mocha" e imprimir o seu conteúdo no console
        Assert.assertTrue(linhas.get(3).getText().contains("Mocha"));
        System.out.println("Linha 4: " + linhas.get(3).getText());
    }
}
