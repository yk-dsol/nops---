package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termconnect;

import java.util.HashMap;
import java.util.ArrayList;
import java.sql.SQLException;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0168MA 追加行
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.LockTermBO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.publishingconnect.PublishingConnectReqBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;

/**
 * <p>[概 要] 東西端末検索処理のコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/09/07 CWK2-0168MA 対応。</p>
 * <p>[履 歴] 2017/06/06 III-V1-5-1 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.6 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/9/7 西田 淳 CWK2-0168MA 機能改善
 * @author 2017/06/06 田頭 翼 III-V1-5-1 変更
 * @see AbstractPublishingBC
 */
public final class SelectTermEastWestBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectTermEastWestBC.java,v 1.6 2017/06/19 08:37:09 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "東西端末管理検索処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectTermEastWestBC.class);

    /**
     * コネクションです。
     */
    private DBConnection conn;

    /**
     * 東西端末情報を取得するキーです。
     */
    public static final String EASTWEST_TERM_INFO = "EASTWEST_TERM_INFO";

    /**
     * 接続OPCの端末情報を取得するキーです。
     */
    public static final String NORMAL_OPC = "NORMAL";

    /**
     * 逆側OPCの端末情報を取得するキーです。
     */
    public static final String REVERSE_OPC = "REVERSE";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SelectTermEastWestBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 東西の端末管理を検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        // コネクションの取得
        conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 電文を解析
        PublishingConnectReqBO reqMessage = (PublishingConnectReqBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);


        // 検索パラメータを設定
        TerminalBO param = new TerminalBO();

        param.setIpAddress(reqMessage.getSenderIpAddress());
        param.setTermSbt(reqMessage.getUserKbnCd());


        HashMap map = new HashMap();
        SelectTermDAO selTerm = new SelectTermDAO(FUNCTION_NAME, param.getRecUpdateId());

        ArrayList resultPrimeTerminfo = null;

        try {
            // 接続OPCの端末情報を取得
            param.setReverseOpcAccessFlg(false);
            resultPrimeTerminfo = (ArrayList)selTerm.select(conn, param);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (resultPrimeTerminfo.size() > 0) {
            map.put(NORMAL_OPC, resultPrimeTerminfo.get(0));
        }


        // 激甚運用中以外で且つ、逆側OPCへのDBアクセスが可能である場合
        // III-V1-5-1 修正開始
        // if (!PublishingUtil.isSvreOpretion()
// CWK2-0168MA 修正行
//                && !((Boolean)context.get(TermConnectLockTermBC.REVERSE_DB_ERROR_FLG)).booleanValue()) {
        //        && !((LockTermBO)context.get(LockTermBO.LOCK_INFO)).getDbLinkErrorFlg()) {
        if (!((LockTermBO)context.get(LockTermBO.LOCK_INFO)).getDbLinkErrorFlg()) {
        // III-V1-5-1 修正終了
            ArrayList resultSecondTerminfo = null;

            try {
                dblinkFlg = new Boolean(true);

                // 逆側OPCの端末情報を取得
                param.setReverseOpcAccessFlg(true);
                resultSecondTerminfo = (ArrayList)selTerm.select(conn, param);

                if (resultSecondTerminfo.size() > 0) {
                    map.put(REVERSE_OPC, resultSecondTerminfo.get(0));
                }

            } catch (SQLException sqlEx) {
                throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
            }
        }

        context.put(EASTWEST_TERM_INFO, map);

        if (MHH.isDebug()) {
            MHH.debug("End " + this.getClass().getName());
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
 * $Log: SelectTermEastWestBC.java,v $
 * Revision 1.6  2017/06/19 08:37:09  t.tagashira
 * 製造レビュー＿コメント票（様式）V4 - 端末接続処理関連（サーバ側）.xlsのNo.73の反映
 *
 */
