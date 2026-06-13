public class EventService {
    private User user;
    private  VIPUser vipUser;
    private  Event event;

    public EventService(User user, VIPUser vipUser, Event event) {
        this.user = user;
        this.vipUser = vipUser;
        this.event = event;
    }



    public  void  registerUser(){
        if(event.getCurrentCount() < event.getMaxParticipants()){
            event.setCurrentCount(event.getCurrentCount() + 1);
            System.out.println("Пользователь зарегистрирован");
        }else {
            System.out.println("Мест нет!");
        }
    }    public void cancelRegistration() {
        if (event.getCurrentCount() > 0) {
            event.setCurrentCount(event.getCurrentCount() - 1);
            System.out.println("Регистрация отменена");
        } else {
            System.out.println("Нет зарегистрированных пользователей");
        }
    }

    public void showAllInfo() {
        user.printInfo();
        vipUser.printInfo();

        System.out.println("ID мероприятия: " + event.getId());
        System.out.println("Название: " + event.getTitle());
        System.out.println("Тип: " + event.getEventType());
        System.out.println("Максимум участников: " + event.getMaxParticipants());
        System.out.println("Зарегистрировано: " + event.getCurrentCount());
    }

    public void print(Person person) {
        person.showInfo();
    }
}

