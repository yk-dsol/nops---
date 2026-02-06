package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termconnect;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;

/**
 * <p>[概 要] 端末接続処理の抽象コンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @see AbstractPublishingBC
 */
public abstract class AbstractTermConnectBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractTermConnectBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 逆側OPCアクセス有無フラグを取得するキーです。
     */
    public static final String REVERSE_ACCESS_FLG = "REVERSE_ACCESS_FLG";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    protected AbstractTermConnectBC(BusinessComponentContext context) {

        super(context);
        context.put(REVERSE_ACCESS_FLG, new Boolean(false));
    }
}

/*
 * $Log: AbstractTermConnectBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */