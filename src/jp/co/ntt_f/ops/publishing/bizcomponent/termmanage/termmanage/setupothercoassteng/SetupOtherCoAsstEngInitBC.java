package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupothercoassteng;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupothercoassteng.SetupOtherCoAsstEngBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 他社資産エンジン解除設定の初期表示情報取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平田 幸士
 */
public final class SetupOtherCoAsstEngInitBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupOtherCoAsstEngInitBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_OTHER_CO_ASST_ENG_INIT_BC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupOtherCoAsstEngInitBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SetupOtherCoAsstEngInitBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException       SQLエラー
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        try {
            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            // 電文返信用BOの作成
            SetupOtherCoAsstEngBO resMessage = new SetupOtherCoAsstEngBO();
            resMessage = (SetupOtherCoAsstEngBO)req;

            if (req != null) {
                resMessage.setUserId(req.getUserId());
            }

            List cmbList = null;  // コンボ情報取得結果格納用コレクション

            if (!PublishingUtil.isSvreOpretion()) {
                // OPC取得範囲フラグ
                resMessage.setCheckOpcSbt(getOpcRange(conn, resMessage));

                // 個別区域の割り当てあれば検索を行う
                if (resMessage.getCheckOpcSbt() != 0) {
                    // 通常運用コンボ検索
                    SelectSetupOtherCoAsstEngTkeCmbDAO cmbDAO
                        = new SelectSetupOtherCoAsstEngTkeCmbDAO(req.getPersonalUserId());
                    // コンボ情報の取得
                    cmbList = (List)cmbDAO.select(conn, resMessage);
                } else {
                    cmbList = new ArrayList();
                }

            } else {
                // 激甚運用コンボ検索
                SelectSetupOtherCoAsstEngTkeCmbSvreDAO cmbDAO
                    = new SelectSetupOtherCoAsstEngTkeCmbSvreDAO(req.getPersonalUserId());
                // コンボ情報の取得
                cmbList = (List)cmbDAO.select(conn, resMessage);
            }

            resMessage.setAreaList(cmbList);

            //初期情報が取得できない場合、エラー電文を生成
            if (resMessage.getAreaList().isEmpty()) {
                if (MHH.isDebug()) {
                    MHH.debug("エンジンが存在しない場合:");
                }
                resMessage.setDialogMessageId("CB14002");
                resMessage.setDialogMessage(MessageHandlerUtil.getMessage("CB14002"));
                resMessage.setProcessResult(ProcessResultConstants.ERROR);
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);
                throw new EscapeBusinessComponentException();
            }

            // 監視解除エンジン情報取得用DAO生成
            SelectSetupOtherCoAsstEngCnclInfoDAO cncDAO
                = new SelectSetupOtherCoAsstEngCnclInfoDAO(req.getPersonalUserId());
            // 監視解除エンジン情報の取得
            List cnclList = (List)cncDAO.select(conn, resMessage);
            //返信用BOに監視解除エンジン情報リストをセット
            resMessage.setOutCnclList(cnclList);

            //返信BOのセット
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] OPC単位での取得範囲を示すフラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    conn DBコネクション
     * @param    bo   ビジネスオブジェクト
     * @return   取得範囲フラグ
     * @throws   SQLException SQL例外
     */
    private int getOpcRange(DBConnection conn, SetupOtherCoAsstEngBO bo)
    throws SQLException {

        int flg = 0;

        SelectSetupOtherCoAsstEngCheckOpcsbtDAO checkDAO
            = new SelectSetupOtherCoAsstEngCheckOpcsbtDAO(bo.getPersonalUserId());

        // 表示範囲を設定
        Iterator it = checkDAO.select(conn, bo).iterator();

        while (it.hasNext()) {
            flg += ((SetupOtherCoAsstEngBO)it.next()).getCheckOpcSbt();
        }

        if (flg == bo.getOpcSbtCd()) {
            // DBリンク更新
            dblinkFlg = new Boolean(false);
        } else if (flg != bo.getOpcSbtCd()) {
            // DBリンク更新
            dblinkFlg = new Boolean(true);
        } else if (flg == (OpsSbtCdConstants.EAST + OpsSbtCdConstants.WEST)) {
            // DBリンク更新
            dblinkFlg = new Boolean(true);
        }

        return flg;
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
 * $Log: SetupOtherCoAsstEngInitBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */