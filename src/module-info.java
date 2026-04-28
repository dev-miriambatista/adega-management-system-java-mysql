module Adega {
    requires java.sql;
    requires mysql.connector.j;

    exports MAIN;
    exports CONTROLLER;
    exports MODEL;
    exports SERVICE;
    exports VIEW;
    exports REPOSITORY;
    exports UTIL;
}
