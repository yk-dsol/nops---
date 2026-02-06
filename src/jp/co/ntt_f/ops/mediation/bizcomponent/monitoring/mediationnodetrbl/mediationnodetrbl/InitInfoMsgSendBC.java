package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mediationnodetrbl.mediationnodetrbl;

import java.sql.SQLException;
import java.util.Collection;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0004 SP 追加行
import jp.co.ntt_f.ops.mediation.base.services.eis.mure.MureUtil;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
// CWK2-0004 SP 削除行
//import jp.co.ntt_f.ops.message.eis.mure.UnitInitInfoReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
// CWK2-0004 SP 削除行
//import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] 初期情報電文送信処理クラスです。</p>
 * <p>[詳 細] 新たに収容された通信サーバに接続しているセンタ接続装置に対し、
 *            初期情報要求電文を送信します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/17 CWK2-0128 対応。
 *            2006/05/15 CWK2-0004 SP 対応。
 *            2006/05/15 CWK2-0201 SI4 対応。</p>
 *            2012/04/02 II-V1-5-3 変更</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伴 宏瑛
 * @author 2006/05/15 伴 宏瑛 CWK2-0004 SP バグ修正
 * @author 2006/05/15 伴 宏瑛 CWK2-0201 SI4 バグ修正
 * @author 2012/04/02 京谷 和浩 II-V1-5-3 変更
 */
final class InitInfoMsgSendBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InitInfoMsgSendBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "初期情報電文送信処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(InitInfoMsgSendBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public InitInfoMsgSendBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContext 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext newContext)
        throws BusinessComponentException, EscapeBusinessComponentException {

        try {

            // コネクションの取得
            DBConnection conn = (DBConnection)newContext.get(DB_CONNECTION_KEY);

            // センタ接続装置情報取得用ＢＯの作成
            CenterDivGetBO centerDivGetBO = new CenterDivGetBO();
            centerDivGetBO.setIpAddress(AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS));

            // センタ接続装置情報を取得
            CenterDivGetDAO centerDivGetDAO = new CenterDivGetDAO();
            Collection coll = centerDivGetDAO.select(conn, centerDivGetBO);

            // CWK2-0201 SI4 追加開始
            // 情報転送装置状態管理を更新
            // II-V1-5-3 削除開始
            //InitInfoREUpdDAO initInfoREUpdDAO = new InitInfoREUpdDAO(null);
            //initInfoREUpdDAO.update(conn, centerDivGetBO);
            // II-V1-5-3 削除終了
            // CWK2-0201 SI4 追加終了

            // 取得したセンタ接続装置が１件でもある場合
            if (!coll.isEmpty()) {

                Iterator iter = coll.iterator();

                // CWK2-0004 SP 修正開始
                //// 取得したセンタ接続装置分だけ繰り返す
                //while (iter.hasNext()) {
                //
                //    String strCenterDivId = (String)iter.next();
                //
                //    if (MHH.isDebug()) {
                //        MHH.debug("初期情報電文送信先: " + strCenterDivId);
                //    }
                //
                //    UnitInitInfoReqBO unitInitInfoReqBO = new UnitInitInfoReqBO();
                //
                //    sendToMureIndirectly(strCenterDivId, unitInitInfoReqBO);
                //
                //}
                // 取得したIPアドレス分だけ繰り返す
                while (iter.hasNext()) {

                    String strIPAddress = (String)iter.next();

                    if (MHH.isDebug()) {
                        MHH.debug("パス切断MURE-IP: " + strIPAddress);
                    }

                    // MUREとのパスを切断
                    MureUtil.disconnect(strIPAddress);

                }
                // CWK2-0004 SP 修正終了

            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        // CWK2-0004 SP 削除開始
        //} catch (ComwareEisConnectionException e) {
        //    throw new BusinessComponentException(e.getMessage(), e);
        // CWK2-0004 SP 削除終了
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
 * $Log: InitInfoMsgSendBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
