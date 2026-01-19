package Cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="src/test/java/Cucumber",glue="Project1.StepDefinitions",
monochrome=true,plugin= {"html:target/cucmber.html"}) //asking cucmber to run that particular feature file with given stepdefinitions file using glue, which tyoe of report under plugin
public class TestNGtestrunner extends AbstractTestNGCucumberTests {

}


select * from employee where emp_no='123';

select * from employee where emp_no BETWEEN 200 AND 100;

select * from employee ORDER BY emp_no ASC;

select * from employee where emp_name IN ('qteu', 'qe');

select count(*) from employee

select MAX(dalary) from emploee

select dept, AVG(salary) from employee group By DEPT

select MAX(salary) from employee where salary < (select MAX(salary) from employee)
