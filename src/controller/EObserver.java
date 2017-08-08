package controller;

public interface EObserver<T> {

    void update(EObserver<? extends T> s, T arg);

}
