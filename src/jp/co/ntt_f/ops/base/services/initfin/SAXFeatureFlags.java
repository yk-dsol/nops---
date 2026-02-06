package jp.co.ntt_f.ops.base.services.initfin;

/**
 * <p>[概 要] org.xml.sax.XMLReader に設定する機能名のコレクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスはインスタンス化できません。また、このクラスに
 *            定義される定数も全て String オブジェクトのため不変となります。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class SAXFeatureFlags {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SAXFeatureFlags.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 標準機能名のプレフィックスです。
     */
    private static final String STANDARD_PREFIX = "http://xml.org/sax/features/";

    /**
     * 妥当性検査の機能名です。
     */
    public static final String VALIDATION = STANDARD_PREFIX + "validation";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private SAXFeatureFlags() {
    }

}

/*
 * $Log: SAXFeatureFlags.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
