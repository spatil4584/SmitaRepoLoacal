Feature: Login functionality
 
  Scenario Outline: Valid TextBox
  
  
    Given user is on Home page
    When user click on textBox and enters "<Username>" and "<Email>"
    And user enter "<CurrentAddress>" and "<PermanentAddress>"
    Then user click on Submit button

    Examples:
    |Username|Email|CurrentAddress|PermanentAddress|
    |Sanjana|Sanjana@exp.com|218 baker street , London|218 baker street , London|
	|Smita|	Smita@exp.com|218 baker street ,  kalyan|218 baker street , kalyan|
