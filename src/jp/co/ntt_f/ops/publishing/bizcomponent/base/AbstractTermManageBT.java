package jp.co.ntt_f.ops.publishing.bizcomponent.base;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
// CWK2-0102MA 削除開始
//import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
//import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
//import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.healthcheck.HealthCheckManager;
// CWK2-0102MA 削除終了

/**
 * <p>[概 要] コンポーネントの抽象クラスの端末管理用ラッパクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/08/25 CWK2-0102MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 * @author 2006/08/25 西田 淳 CWK2-0102MA バグ修正
 * @see AbstractPublishingBT
 */
public abstract class AbstractTermManageBT extends AbstractPublishingBT {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractTermManageBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractTermManageBT() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 親クラスのコンストラクタを実行します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    protected AbstractTermManageBT(BusinessComponentContext context) {
        super(context);
// CWK2-0102MA 削除開始
//        // メッセージから端末管理IDを取得します
//        AbstractCsMessage message = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
//        String clientId = message.getTermId();

//        // ヘルスチェック中の場合はタイマーを初期化します
//        HealthCheckManager manager = HealthCheckManager.getInstance();
//        if (manager.containsKey(clientId)) {
//
//            // ヘルスチェックタイマー初期化処理
//            manager.startHealthCheck(clientId);
//
//            // 端末異常監視タイマー終了処理
//            manager.endTroubleCheck(clientId);
//        }
// CWK2-0102MA 削除終了
    }

}

/*
 * $Log: AbstractTermManageBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */