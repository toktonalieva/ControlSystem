//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    User user = new User(122345678,"Aidana", 23,"Aidana@gmail.com");

    VIPUser vipUser = new VIPUser(2134567,"Saule", 25, "Saule@gmail.com",400 );

    Event event = new Event(1, "Girls", EventType.TRAINING, 15, 7 );

    EventService service = new EventService(user, vipUser, event);
    service.registerUser();
    service.showAllInfo();
    service.cancelRegistration();
    service.print(user);
    service.print(vipUser);
}
