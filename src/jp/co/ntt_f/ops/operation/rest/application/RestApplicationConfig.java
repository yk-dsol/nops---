package jp.co.ntt_f.ops.operation.rest.application;

import org.glassfish.jersey.server.ResourceConfig;
import javax.ws.rs.ApplicationPath;

/**
 * <p>[概 要] RESTのアプリケーションサーブレット起動用クラスです。</p>
 * <p>[詳 細] JerseyのResourceConfigを継承し、処理をJerseyのサーブレットコンテナに委譲します。</p>
 * <p>[備 考] Jerseyのサーブレットコンテナから起動されます。</p>
 * <p>[環 境] JavaSE8, WebLogic 12.2.1</p>
 * <p>Copyright(c) 2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * 
 * @author 陳 ろ
 */
@ApplicationPath("v1")
public class RestApplicationConfig extends ResourceConfig {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * リソースのパッケージを格納する変数です。
     */
    private static final String RESOURCE_PACKAGE = "jp.co.ntt_f.ops.operation.rest.resources";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RestApplicationConfig() {
        packages(RESOURCE_PACKAGE);
    }
}

/*
 * $Log$
 */