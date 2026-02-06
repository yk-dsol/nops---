package jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.eis.node.items.AutoDevFlg;
import jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractMonitoringBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応基本存在チェック用クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/05/26 藤本 勇人 初版
 */
public class SupportBasicSearchBC extends AbstractMonitoringBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportBasicSearchBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名を格納し、返却します。
     */
    private static final String FUNCTION_NAME = "対応基本存在チェック用クラス";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SupportBasicSearchBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public SupportBasicSearchBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 対応基本存在チェックを行います。</p>
     * <p>[詳 細] 直近の対応基本情報取得を行います。<br>
     *            EditInfoAlarmBOに対応基本IDを設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext componentContext)
            throws BusinessComponentException, EscapeBusinessComponentException {


        if (MHH.isDebug()) {
            MHH.debug("SupportBasicSearchBC:START");
        }

        EditInfoAlarmBO reqBo = (EditInfoAlarmBO)componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // データコネクション
        DBConnection conn = (DBConnection) componentContext.get(DB_CONNECTION_KEY);

        try {

            // 対応基本ＩＤ取得済み、自動配信・アラーム管理対象外の場合は
            // 直近対応の取得対象外
            if (reqBo.getTaiouId() == NullValueConstants.LONG_NULL
                    && reqBo.getAlarmAnalyzeFlg() == true
                    && ( reqBo.getAutoDelivFlg() == (int)AutoDevFlg.TARGET.getValue()
                            || reqBo.getHeHuFlg() == HeHuFlgConstants.GENERATING )) {
             
                long taiouId = NullValueConstants.LONG_NULL;

                // 対応基本の存在チェック（直近）を行います
                // 当時対応基本が無い場合の処理なので、当日の対応基本は除きます
                SupportBasicSearchDAO dao = new SupportBasicSearchDAO();
                ArrayList result = (ArrayList)dao.selectMikanryo(conn,reqBo);

                if (result != null && result.size() > 0) {
                    taiouId = Long.parseLong(((HashMap)result.get(0)).get("A_TAIOU_ID").toString());
                }

                // EditInfoAlarmBOに対応基本IDを設定します。
                if (taiouId != NullValueConstants.LONG_NULL){
                    reqBo.setTaiouId(taiouId);
                }

            }

        } catch (SQLException e){
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            // 結果情報を返却します。
            componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, reqBo);
            if (MHH.isDebug()) {
                MHH.debug("SupportBasicSearchBC:END");
            }
        }
    
    }
    
    /**
     * <p>[概 要] 実行機能名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }
}

/*
 * $Log: SupportBasicSearchBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
