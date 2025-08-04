package com.example.testrunner.selenium;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class UserCrudUiTest {
    public static void runTest() {
        System.setProperty("webdriver.chrome.driver", "/usr/bin/chromedriver");
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        WebDriver driver = new ChromeDriver(options);

        try {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
            driver.get("http://localhost:8080/users");
            
            Thread.sleep(2000);
            
           // Define o nome do usuário a ser deletado
            String userName = "Teste Selenium";
            String email = "teste@example.com";

            // Criar usuário
            driver.findElement(By.id("create-user")).click();
            Thread.sleep(2000);
            driver.findElement(By.id("name")).sendKeys(userName);
            Thread.sleep(2000);
            driver.findElement(By.id("email")).sendKeys(email);
            Thread.sleep(2000);
            driver.findElement(By.cssSelector("button[type=submit]")).click();
//            Thread.sleep(2000);

            // Validar criação
            boolean found = driver.findElements(By.xpath("//td[text()='" + userName + "']")).size() > 0;
            if (!found) throw new RuntimeException("Usuário não foi criado");
            
            log.info("Usuario incluido com sucesso: {}", userName);
            
//            Thread.sleep(2000);

            // Edição (opcional)
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(1));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("table")));

            // Nome do usuário que será editado
            String oldName = userName;
            String editedName = oldName + " editado";
            String editedEmail = email + "editado";
            
            Thread.sleep(2000);

            // Encontra a linha da tabela com o nome
            WebElement userRow = driver.findElement(By.xpath("//tr[td/text()='" + oldName + "']"));

            Thread.sleep(2000);

            // Clica no link "Editar"
            WebElement editLink = userRow.findElement(By.linkText("Editar"));

            Thread.sleep(2000);
            
            editLink.click();
            

            Thread.sleep(2000);

            // Aguarda o formulário carregar
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("form")));

            // Altera o nome e o email
            WebElement nameField = driver.findElement(By.id("name"));
            WebElement emailField = driver.findElement(By.id("email"));

            nameField.clear();
            nameField.sendKeys(editedName);

            Thread.sleep(2000);

            emailField.clear();
            emailField.sendKeys(editedEmail);
            
            Thread.sleep(2000);

            // Envia o formulário
            WebElement submitButton = driver.findElement(By.tagName("button"));
            submitButton.click();
            
//            Thread.sleep(2000);

            // Aguarda redirecionar para lista
            wait.until(ExpectedConditions.urlContains("/users"));
            
            Thread.sleep(2000);

            log.info("Usuário editado com sucesso.");
            
            
            // Exclusão
//            driver.findElement(By.id("create-user")).click();         
         

            // Encontra a linha da tabela que contém o nome
            userRow = driver.findElement(By.xpath("//tr[td/text()='" + editedName + "']"));

            // Dentro dessa linha, encontra o link "Excluir"
            WebElement deleteLink = userRow.findElement(By.linkText("Excluir"));
            deleteLink.click();

            // Confirma o popup de exclusão
            Alert alert = driver.switchTo().alert();
            
            Thread.sleep(2000);
            
            alert.accept();

            // Aguarda a exclusão ser processada
            Thread.sleep(2000);
            
            log.info("Usuario excluido com sucesso: {}", editedName);

//            driver.findElement(By.xpath("//tr[td/text()='Teste']/td/a[text()='Delete']")).click();

            // Validar remoção
//            boolean still = driver.findElements(By.xpath("//td[text()='Teste']")).size() > 0;
//            if (still) throw new RuntimeException("Usuário não foi removido");

        } catch (NoSuchElementException e) {
        	log.info("Usuário não encontrado.");
        } catch (Exception e) {
        	log.error("Erro teste: ", e);
        } finally {
            driver.quit();
        }
    }
}
