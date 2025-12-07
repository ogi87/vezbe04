/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package component.table.model;

import domain.Person;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Gaga
 */
public class MyPersonTableModel extends AbstractTableModel{
    
    List<Person> persons;
    
    //Redovi tabele = elementi liste

    public MyPersonTableModel(List<Person> persons) {
        this.persons = persons;
    }

    //koliko redova ima tabela?
    @Override
    public int getRowCount() {
        if(persons==null)
            return 0;
        else
            return persons.size();
    }

    //koliko kolona ima tabela?
    @Override
    public int getColumnCount() {
        return 6;
    }

    //vraca vrednost koja treba da bude prikazana u celiji tabele na zadatom redu (rowIndex) i koloni (columnIndex)
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Person person = persons.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return person.getFirstname();
            case 1:
                return person.getLastname();
            case 2:
                return person.getBirthday();
            case 3:
                return person.getCity();
            case 4:
                return person.getGender();
            case 5:
                return person.isMarried();
            default:
                throw new AssertionError();
        }    
    }
 
    //postavljanje naziva kolona
    @Override
    public String getColumnName(int column) {
        String[] columnNames = {"firstname", "lastname", "birthday", "city", "gender", "married"};
        return columnNames[column]; 
    }
}
