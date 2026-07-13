package ru.nuthatch.desktop.platform.auth.service;

public interface AuthListener {

    void onUserCode(String code, String verificationUri);
}
