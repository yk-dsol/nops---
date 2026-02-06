package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.startreq;

import java.sql.SQLException;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.soap.ISoapMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.util.db.OperatingSiteStateManager;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.soap.equip.DataCreateStartRequestBO;
import jp.co.ntt_f.ops.operation.soap.equip.DataCreateStartResponseBO;
import jp.co.ntt_f.ops.operation.soap.equip.DataCreateStartResponseDetailBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 状態検索ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/06/23 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 松村 康右
 * @author 2017/06/23 陳 ろ III-V1-5-1 変更
 */
public final class DataCreateCheckBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataCreateCheckBC.java,v 1.4 2017/06/30 01:01:16 chin Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
            MessageHandlerUtil.getMessageHandlingHelper(DataCreateCheckBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "状態検索機能";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public DataCreateCheckBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/23 III-V1-5-1 変更。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("＿▲" + FUNCTION_NAME + " 開始▲＿");
        }

        // コネクションの取得
        DBConnection conn = null;

        DataCreateStartRequestBO req =
                (DataCreateStartRequestBO) context.get(ISoapMessage.REQUEST_MESSAGE_KEY);
        DataCreateStartResponseBO res =
                (DataCreateStartResponseBO) context.get(ISoapMessage.RESPONSE_MESSAGE_KEY);

        // BOの作成
        EwOpcBO ewOpc = new EwOpcBO();

        // パラメータのＯＰＣ識別コードを取得し、検索条件にセット
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        ewOpc.setOpcSbtCd(Integer.parseInt(req.getOpcSbtCd()));

        // 検索処理
        EwOpcSelectDAO ewOpcSelDao = new EwOpcSelectDAO(context, req.getUserId());
        Iterator it;

        try {
            // III-V1-5-1 変更行
            //conn = dscProxy.getPrimaryDBConnection();
            conn = dscProxy.getDBConnection(Integer.parseInt(req.getOpcSbtCd()));
            it = ewOpcSelDao.select(conn, ewOpc).iterator();
            if (it.hasNext()) {
                EwOpcBO row = (EwOpcBO)it.next();
                // 「高負荷フラグ」が『１：高負荷』の場合
                if (row.getKouhukaFlg() == 1) {
                    if (MHH.isDebug()) {
                        MHH.debug("高負荷フラグが高負荷");
                    }
                    res.setReturnCd(DataCreateRequestCommon.STATUS_7);
                    res.setRepeatCount(DataCreateRequestCommon.NO_DATA);
                    res.setDetailBO(new DataCreateStartResponseDetailBO[0]);
                // 「高負荷フラグ」が『０：通常』の場合
                } else {
                    // III-V1-5-1 削除開始
                    //// 「激甚フラグ」が『０：通常運用状態』の場合
                    //if (MHH.isDebug()) {
                        //MHH.debug("★激甚フラグ = " + row.getGekijinFlg());
                    //}
                    //if (row.getGekijinFlg() == 0) {
                        //if (MHH.isDebug()) {
                            //MHH.debug("通常運用中...");
                            //MHH.debug("∟データ作成要求OPC識別CD          = " + req.getOpcSbtCd());
                            //MHH.debug("∟稼動サーバーのPRIMARY OPC識別CD  = " + dscProxy.getPrimaryOpcSbtCd());
                        //}
                        //// ＯＰＣ識別コードの比較（要求 ⇔ 基盤）
                        //if (Integer.parseInt(req.getOpcSbtCd()) == dscProxy.getPrimaryOpcSbtCd()) {
                            //// 『０：正常』を返す
                            //res.setReturnCd(DataCreateRequestCommon.STATUS_0);
                        //} else {
                            //// 『６：更新ＤＢスキーマ不一致』を返す
                            //res.setReturnCd(DataCreateRequestCommon.STATUS_6);
                        //}
                    //// 「激甚フラグ」が『１：激甚運用中』の場合
                    //} else if (row.getGekijinFlg() == 1) {
                        //if (MHH.isDebug()) {
                            //MHH.debug("激甚運用中...");
                        //}
                        //// 『０：正常』を返す
                        //res.setReturnCd(DataCreateRequestCommon.STATUS_0);
                    //// 「激甚フラグ」が『２：切替 引き取り中』又は『４：切り戻し 引渡し中』の場合
                    //} else if (row.getGekijinFlg() == 2 || row.getGekijinFlg() == 4) {
                        //if (MHH.isDebug()) {
                            //MHH.debug("データ移動中...");
                            //MHH.debug("∟データ作成要求OPC識別CD          = " + req.getOpcSbtCd());
                            //MHH.debug("∟稼動サーバーのPRIMARY OPC識別CD  = " + dscProxy.getPrimaryOpcSbtCd());
                        //}
                        //// ＯＰＣ識別コードの比較（要求 ⇔ 基盤）
                        //if (Integer.parseInt(req.getOpcSbtCd()) == dscProxy.getPrimaryOpcSbtCd()) {
                            //// 『０：正常』を返す
                            //res.setReturnCd(DataCreateRequestCommon.STATUS_0);
                        //} else {
                            //// 『８：激甚』を返す
                            //res.setReturnCd(DataCreateRequestCommon.STATUS_8);
                            //res.setRepeatCount(DataCreateRequestCommon.NO_DATA);
                            //res.setDetailBO(new DataCreateStartResponseDetailBO[0]);
                        //}
                        //// 「激甚フラグ」が『３：切替 引渡し中』又は『５：切り戻し 引き取り中』の場合
                    //} else if (row.getGekijinFlg() == 3 || row.getGekijinFlg() == 5) {
                        //if (MHH.isDebug()) {
                            //MHH.debug("データ移動中...激甚！");
                        //}
                        //// 『８：激甚』を返す
                        //res.setReturnCd(DataCreateRequestCommon.STATUS_8);
                        //res.setRepeatCount(DataCreateRequestCommon.NO_DATA);
                        //res.setDetailBO(new DataCreateStartResponseDetailBO[0]);
                    //// その他
                    //} else {
                        //if (MHH.isDebug()) {
                            //MHH.debug("激甚フラグが想定外！");
                        //}
                        //// 『９：ＤＢ異常』を返す
                        //res.setReturnCd(DataCreateRequestCommon.STATUS_9);
                        //res.setRepeatCount(DataCreateRequestCommon.NO_DATA);
                        //res.setDetailBO(new DataCreateStartResponseDetailBO[0]);
                    //}
                    // III-V1-5-1 削除終了
                    // III-V1-5-1 追加開始
                    // 自サーバが運用中サイトサーバかをチェック
                    boolean isOperatingSite = OperatingSiteStateManager.isOperatingSite(conn);
                    if(isOperatingSite) {
                        if (MHH.isDebug()) {
                            MHH.debug("通常運用中...");
                        }
                        // 『０：正常』を返す
                        res.setReturnCd(DataCreateRequestCommon.STATUS_0);
                    } else {
                        if (MHH.isDebug()) {
                            MHH.debug("運用中サイトチェックエラー");
                        }
                        // 『８：運用サイト異常』を返す
                        res.setReturnCd(DataCreateRequestCommon.STATUS_8);
                        res.setRepeatCount(DataCreateRequestCommon.NO_DATA);
                        res.setDetailBO(new DataCreateStartResponseDetailBO[0]);
                    }
                    // III-V1-5-1 追加終了
                }
            } else {
                res.setReturnCd(DataCreateRequestCommon.STATUS_9);
                res.setRepeatCount(DataCreateRequestCommon.NO_DATA);
                res.setDetailBO(new DataCreateStartResponseDetailBO[0]);
                if (MHH.isDebug()) {
                    MHH.debug("■Data Not Found!!■");
                }
            }

            if (MHH.isDebug()) {
                MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
            }

        } catch (SQLException e) {

            res.setReturnCd(DataCreateRequestCommon.STATUS_9);
            res.setRepeatCount(DataCreateRequestCommon.NO_DATA);
            res.setDetailBO(new DataCreateStartResponseDetailBO[0]);
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                }
            }
        }
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }
}

/*
 * $Log: DataCreateCheckBC.java,v $
 * Revision 1.4  2017/06/30 01:01:16  chin
 * III-V1-5-1 変更 CDレビュー反映（不要なdebugを削除、コメントを修正）
 *
 */

