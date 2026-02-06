package jp.co.ntt_f.ops.operation.common.bizcomponent.utihonkoseisrch;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.cs.common.utihonkoseisrch.UtiHonKoseiInfoReqMsgBO;
import jp.co.ntt_f.ops.message.cs.common.utihonkoseisrch.UtiHonKoseiInfoRsltMsgBO;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;


/**
 * <p>[概 要] 東西ＯＰＣ識別ＣＤ検索コンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class OpcKbnSrchBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpcKbnSrchBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "東西ＯＰＣ識別ＣＤ検索処理";


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public OpcKbnSrchBC(BusinessComponentContext context) {

        super(context);
    }


    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // コネクションの取得
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

        // 要求電文の取得
        UtiHonKoseiInfoReqMsgBO req = (UtiHonKoseiInfoReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        String userId = req.getUserId();
        String nodataDialogMessageId = req.getNodataDialogMessageId(); // ダイアログメッセージＩＤ
        String nodataDialogMessage = MessageHandlerUtil.getMessage(nodataDialogMessageId); // ダイアログメッセージ

        try {
            // SOPHIA検索処理結果を取得
            UtiHonKoseiSrchRsltBO utiHonKoseiSrchRsltBO =
                (UtiHonKoseiSrchRsltBO) context.get(UtiHonKoseiSrchRsltBO.PARAM_KEY);
            int eigyoCd = utiHonKoseiSrchRsltBO.getEigyoCd(); // 県域支店ＣＤ
            int sotiIdCnt = utiHonKoseiSrchRsltBO.getSotiIdCnt(); // 監視装置ＩＤ件数
            String[] sotiId = utiHonKoseiSrchRsltBO.getSotiId(); // 監視装置ＩＤ

            // 結果電文を生成
            UtiHonKoseiInfoRsltMsgBO rslt = new UtiHonKoseiInfoRsltMsgBO(req);
            // 内訳本体／構成品検索（SOPHIAへのアクセス処理）結果を結果電文へ格納
            rslt.setSotiIdCnt(sotiIdCnt);
            rslt.setSotiId(sotiId);

            // 東西ＯＰＣ識別ＣＤ検索条件格納オブジェクトを生成
            OpcKbnSrchBO opcKbnSrchBO = new OpcKbnSrchBO();
            // 検索条件格納
            opcKbnSrchBO.setEigyoCd(eigyoCd);

            // ☆東西ＯＰＣ識別ＣＤ取得処理実行☆
            OpcKbnGetDAO opcKbnGetDAO = new OpcKbnGetDAO(userId);
            List list = (List) opcKbnGetDAO.select(conn, opcKbnSrchBO);
            if (list.size() > 0) {
                // 該当データ有り

                int opcKbnCd = ((BigDecimal) list.get(0)).intValue(); // 東西ＯＰＣ識別ＣＤ
                rslt.setOpcSbtCd(opcKbnCd);
            } else {
                // 該当データ無し

                // エラー情報を結果電文へ格納
                rslt.setDialogMessageId(nodataDialogMessageId);
                rslt.setDialogMessage(nodataDialogMessage);
                rslt.setProcessResult(ProcessResultConstants.ERROR);
                // 結果電文をコンポーネントコンテキストに格納
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, rslt);
                throw new EscapeBusinessComponentException();
            }

            // 処理ステータスを結果電文へ格納
            rslt.setProcessResult(ProcessResultConstants.NORMAL);
            // 結果電文をコンポーネントコンテキストに格納
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, rslt);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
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
 * $Log: OpcKbnSrchBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
