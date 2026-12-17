package pl.expert;

import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ResourceBundle;
import javax.swing.*;

final class MainWindow extends JFrame {
    private static final long serialVersionUID = 1L;
    private static final ResourceBundle texts = ResourceBundle.getBundle("messages");
    private final ExpertSystem system;
    private final JLabel heading = new JLabel();
    private final JTextArea prompt = new JTextArea(3, 26);
    private final JPanel choices = new JPanel(new GridLayout(0, 1, 0, 8));

    MainWindow(ExpertSystem system) {
        super(texts.getString("title"));
        this.system = system;
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            public void windowClosed(WindowEvent e) { system.close(); }
        });

        JPanel body = new JPanel(new BorderLayout(0, 20));
        body.setBorder(BorderFactory.createEmptyBorder(32, 36, 28, 36));
        body.setBackground(new Color(0x142331));
        heading.setForeground(new Color(0x65E4CF));
        heading.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 16));
        body.add(heading, BorderLayout.NORTH);

        prompt.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 24));
        prompt.setForeground(Color.WHITE);
        prompt.setEditable(false);
        prompt.setFocusable(false);
        prompt.setOpaque(false);
        prompt.setLineWrap(true);
        prompt.setWrapStyleWord(true);
        JPanel center = new JPanel(new BorderLayout(0, 12));
        center.setOpaque(false);
        center.add(prompt, BorderLayout.NORTH);
        choices.setOpaque(false);
        choices.setPreferredSize(new Dimension(420, 158));
        center.add(choices, BorderLayout.CENTER);
        body.add(center, BorderLayout.CENTER);

        JButton restart = new JButton(texts.getString("restart"));
        restart.addActionListener(e -> {
            system.restart();
            refresh();
        });
        body.add(restart, BorderLayout.SOUTH);
        setContentPane(body);
        refresh();
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);
    }

    private void refresh() {
        var options = system.options();
        heading.setText(texts.getString(options.isEmpty() ? "result" : "title"));
        prompt.setText(texts.getString(system.key()));
        choices.removeAll();
        for (Object option : options) {
            JButton button = new JButton(texts.getString(option.toString()));
            button.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 16));
            button.addActionListener(e -> {
                system.choose(option);
                refresh();
            });
            choices.add(button);
        }
        choices.revalidate();
        choices.repaint();
    }
}
