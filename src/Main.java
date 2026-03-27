//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("Задача 1");
        var dog = 8.0;
        System.out.println(dog);
        var cat = 3.6;
        System.out.println(cat);
        var paper = 763789;
        System.out.println(paper);

        System.out.println("Задача 2");
        dog = dog + 4;
        System.out.println(dog);
        cat = cat + 4;
        System.out.println(cat);
        paper = paper + 4;
        System.out.println(paper);

        System.out.println("Задача 3");
        dog = dog - 3.5;
        System.out.println(dog);
        cat = cat - 1.6;
        System.out.println(cat);
        paper = paper - 7639;
        System.out.println(paper);

        var Dog = 8.5;
        var Cat = 6.0;
        var Paper = 7561154;

        System.out.println("Задача 4");
        var friend = 19;
        System.out.println(friend);
        friend = friend + 2;
        System.out.println(friend);
        friend = friend / 7;
        System.out.println(friend);

        System.out.println("Задача 5");
        var frog = 3.5;
        System.out.println(frog);
        frog = frog * 10;
        System.out.println(frog);
        frog = frog / 3.5;
        System.out.println(frog);
        frog = frog + 4;
        System.out.println(frog);

        System.out.println("Задача 6");
        var boxerMass1 = 78.2;
        var boxerMass2 = 82.7;
        var result = boxerMass1 + boxerMass2;
        System.out.println("Общая масса бойцов " + result + " кг");

        var massDifference = boxerMass1 - boxerMass2;
        System.out.println("Разница массы двух бойцов " + massDifference + " кг");

        System.out.println("Задача 7");
        var remainderOfDivision = boxerMass2 % boxerMass1;
        System.out.println("Остаток от деления между двумя весами " + remainderOfDivision + " кг!");

        System.out.println("Задача 8");
        var hours = 640;
        var workingDay = 8;
        var employeesInTheCompany = hours / 8;
        System.out.println("Всего работников в компании - " + employeesInTheCompany + " человек");

        var employees1 = 80.0;
        var employees2 = 94.0;
        var totalEmployees = employees1 + employees2;
        System.out.println("Всего сотрудников если больше на 94 = " + totalEmployees);

        var xHours = hours / totalEmployees;
        System.out.println("Если в компании работает " + totalEmployees + " человека,то всего по " + xHours + " часа работы может быть поделено между сотрудниками");










        System.out.println("Надеюсь всё правильно!!!");

        for (int i = 1; i <= 5; i++) {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            System.out.println("i = " + i);
        }
    }
}