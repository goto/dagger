package com.gotocompany.dagger.core.sink.influx;

import org.influxdb.InfluxDB;
import okhttp3.OkHttpClient;
import org.influxdb.InfluxDBFactory;

import java.io.Serializable;
import java.util.concurrent.TimeUnit;

/**
 * The Influx db factory wrapper.
 */
public class InfluxDBFactoryWrapper implements Serializable {

    /**
     * Connect influx db with explicit HTTP timeouts.
     *
     * @param url               the url
     * @param username          the username
     * @param password          the password
     * @param connectTimeoutMs  the connect timeout in milliseconds
     * @param responseTimeoutMs how long to wait for the server's response, in milliseconds (OkHttp read timeout)
     * @param writeTimeoutMs    the write timeout in milliseconds
     * @return the influx db
     */
    public InfluxDB connect(String url, String username, String password,
                            int connectTimeoutMs, int responseTimeoutMs, int writeTimeoutMs) {
        OkHttpClient.Builder client = new OkHttpClient.Builder()
                .connectTimeout(connectTimeoutMs, TimeUnit.MILLISECONDS)
                .readTimeout(responseTimeoutMs, TimeUnit.MILLISECONDS)
                .writeTimeout(writeTimeoutMs, TimeUnit.MILLISECONDS);
        return InfluxDBFactory.connect(url, username, password, client);
    }
}
