package UI;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Locale;

import de.vandermeer.asciitable.AsciiTable;
import de.vandermeer.asciitable.CWC_LongestLine;
import de.vandermeer.skb.interfaces.transformers.textformat.TextAlignment;

public class Elements {

    public static void makeMenu(String[] menuOptions) {
        AsciiTable at = new AsciiTable();

        at.addRule();

        for (int i = 0; i < menuOptions.length; i++) {
            at.addRow(i+1, menuOptions[i]);
        }

        at.addRule();
        at.getRenderer().setCWC(new CWC_LongestLine());
        at.setPaddingLeftRight(1);

        System.out.println(at.render());

    }

    public static void table(ResultSet rs) {

        AsciiTable at = new AsciiTable();

        at.addRule();
        at.addRow("ID", "NAME", "AGE", "DESIGNATION", "EXP");
        at.addRule();

        try {
            while (rs.next()) {
                int id = rs.getInt("id");
                int age = rs.getInt("age");
                int exp = rs.getInt("experience");
                String name = rs.getString("name");
                String designation = rs.getString("designation").toUpperCase(Locale.ROOT);

                at.addRow(id, name, age, designation, exp);

            }
        }
        catch (SQLException e) {
            System.out.println("ERROR PRINTIN DATA");
            e.printStackTrace();
        } finally {
            at.addRule();
            at.getRenderer().setCWC(new CWC_LongestLine());
            at.setTextAlignment(TextAlignment.CENTER);
            at.setPaddingLeftRight(2);
            System.out.println(at.render());
        }

    }
}
