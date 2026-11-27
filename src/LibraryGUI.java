import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;

public class LibraryGUI {
    private static Member currentMember = null;
    private static void refreshTable(Library library, DefaultTableModel model){
        model.setRowCount(0);
        for(Book book : library.getBooks()){
            String status = book.isRented() ? "대여 중" : "대여 가능";
            model.addRow(new Object[]{book.getTitle(), book.getAuthor(), status});
        }
    }
    public static void main(String[] args) {
        JFrame frame = new JFrame("도서 대출 관리");
        frame.setSize(1000, 750);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Library library = new Library();

        String[] columns = {"제목", "저자", "상태"};
        DefaultTableModel model = new DefaultTableModel(columns, 0){
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; //모든 칸 편집 불가
            }
        };
        JTable table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JTextField titleField = new JTextField(10);//칸 너비
        JTextField authorField = new JTextField(10); //칸 너비
        JTextField idField = new JTextField(8);//칸 너비
        JPasswordField pwField = new JPasswordField(8);//칸 너비

        JButton addBookButton = new JButton("책 등록");
        JButton addMemberButton = new JButton("회원 등록");
        JButton rentButton = new JButton("대여");
        JButton returnButton = new JButton("반납");
        JButton loginButton = new JButton("로그인");
        JButton logoutButton = new JButton("로그아웃");

        JPanel bookPanel = new JPanel();
        bookPanel.add(new JLabel("제목"));
        bookPanel.add(titleField);
        bookPanel.add(new JLabel("저자"));
        bookPanel.add(authorField);
        bookPanel.add(addBookButton);

        JPanel memberPanel = new JPanel();
        JLabel messageLabel = new JLabel(" ");

        memberPanel.add(new JLabel("ID"));
        memberPanel.add(idField);
        memberPanel.add(new JLabel("PW"));
        memberPanel.add(pwField);
        memberPanel.add(addMemberButton);
        memberPanel.add(loginButton);
        memberPanel.add(logoutButton);
        logoutButton.setEnabled(false);
        memberPanel.add(rentButton);
        rentButton.setEnabled(false);
        memberPanel.add(returnButton);
        returnButton.setEnabled(false);
        memberPanel.add(messageLabel); //로그인 버튼 옆

        frame.add(bookPanel, BorderLayout.NORTH); //상단
        frame.add(new JScrollPane(table), BorderLayout.CENTER); //중앙
        frame.add(memberPanel, BorderLayout.SOUTH); //하단

        refreshTable(library, model);

        addBookButton.addActionListener(e -> {
            String title = titleField.getText().trim();
            String author = authorField.getText().trim();

            if(title.isEmpty() || author.isEmpty()){
                JOptionPane.showMessageDialog(frame, "제목과 저자를 모두 입력해주세요.");
                return;
            }
            try{
                library.addBook(new Book(title, author));
                refreshTable(library, model);
                titleField.setText(""); //입력칸 비우기
                authorField.setText(""); //입력칸 비우기
            }catch (LibraryException ex){
                JOptionPane.showMessageDialog(frame, ex.getMessage());
            }
        });

        addMemberButton.addActionListener(e -> {
            String memberID = idField.getText().trim();
            String memberPW = new String(pwField.getPassword());

            if(memberID.isEmpty() || memberPW.isEmpty()){
                JOptionPane.showMessageDialog(frame, "ID와 PW를 모두 입력해주세요.");
                return;
            }
            try{
                library.addMember(new Member(memberID, memberPW));
                idField.setText(""); //입력칸 비우기
                pwField.setText(""); //입력칸 비우기
                JOptionPane.showMessageDialog(frame, "새로운 회원이 등록되었습니다.");
            }catch (LibraryException ex){
                JOptionPane.showMessageDialog(frame, ex.getMessage());
            }
        });

        loginButton.addActionListener(e -> {
            String memberID = idField.getText().trim();
            String memberPW = new String(pwField.getPassword());

            if(memberID.isEmpty() || memberPW.isEmpty()){
                messageLabel.setForeground(Color.RED);
                messageLabel.setText("ID와 PW를 입력해주세요.");
                return;
            }

            try {
                currentMember = library.login(memberID, memberPW);
                messageLabel.setForeground(Color.BLUE);
                messageLabel.setText(memberID + " 님 환영합니다.");
                pwField.setText("");
                rentButton.setEnabled(true);
                returnButton.setEnabled(true);
                logoutButton.setEnabled(true);
                loginButton.setEnabled(false);
                idField.setEnabled(false);
                pwField.setEnabled(false);
            }
            catch(LibraryException ex){
                currentMember = null;
                rentButton.setEnabled(false);
                returnButton.setEnabled(false);
                messageLabel.setForeground(Color.RED);
                messageLabel.setText(ex.getMessage());
                pwField.setText("");
                pwField.requestFocus();
            }
        });

        logoutButton.addActionListener(e -> {
            currentMember = null;
            rentButton.setEnabled(false);
            returnButton.setEnabled(false);
            logoutButton.setEnabled(false);
            loginButton.setEnabled(true);
            idField.setEnabled(true);
            pwField.setEnabled(true);
            idField.setText("");
            messageLabel.setText(" ");
        });

        rentButton.addActionListener(e -> {
            int row = table.getSelectedRow();
            if(row==-1){
                JOptionPane.showMessageDialog(frame, "책을 선택해주세요.");
                return;
            }
            String title = (String) model.getValueAt(row, 0); //0번 열 제목

            try{
                library.rentBook(currentMember.getMemberID(), title);
                JOptionPane.showMessageDialog(frame, title + "이(가) 대여되었습니다.");
                refreshTable(library, model);
            }catch (LibraryException ex){
                JOptionPane.showMessageDialog(frame, ex.getMessage());
            }
        });

        returnButton.addActionListener(e -> {
            int row = table.getSelectedRow();
            if(row==-1){
                JOptionPane.showMessageDialog(frame, "책을 선택해주세요.");
                return;
            }
            String title = (String) model.getValueAt(row, 0); //0번 열 제목

            try{
                library.returnBook(currentMember.getMemberID(), title);
                JOptionPane.showMessageDialog(frame, title + "이(가) 반납되었습니다.");
                refreshTable(library, model);
            }catch (LibraryException ex){
                JOptionPane.showMessageDialog(frame, ex.getMessage());
            }
        });

        //폰트 설정
        Font font = new Font("SansSerif", Font.PLAIN, 14); //산세리프
        titleField.setFont(font);
        messageLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
        table.setFont(font);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 14));

        //색상 설정
        frame.getContentPane().setBackground(new Color(255, 255, 255)); //창 바탕색
        bookPanel.setBackground(new Color(240, 238, 233));
        memberPanel.setBackground(new Color(240, 238, 233));
        table.setGridColor(new Color(240, 238, 233));

        //간격 설정
        bookPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); //여백
        table.setRowHeight(28); //줄 높이
        ((DefaultTableCellRenderer) table.getTableHeader().getDefaultRenderer())
                .setHorizontalAlignment(SwingConstants.CENTER);
        frame.setVisible(true);
    }
}
