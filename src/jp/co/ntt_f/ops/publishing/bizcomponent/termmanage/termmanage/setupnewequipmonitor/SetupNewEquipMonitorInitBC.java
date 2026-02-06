package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupnewequipmonitor;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 新設中設備監視設定画面初期表示情報取得ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2007/01/17 v2_2-20 変更 </p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 後藤 正樹
 * @author 2007/01/17 小西仁志 v2_2-20変更
 */
public final class SetupNewEquipMonitorInitBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupNewEquipMonitorInitBC.java,v 1.4 2017/06/26 09:19:55 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_NEW_EQUIP_MONITOR_INIT_BC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupNewEquipMonitorInitBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SetupNewEquipMonitorInitBC(BusinessComponentContext context) {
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

        try {

            if (MHH.isDebug()) {
                MHH.debug("Start:" + FUNCTION_NAME);
            }

            //設備設定情報取得格納領域(List)
            List resultList = new ArrayList();
            //設備設定情報取得格納領域(Iterator)
            Iterator result = null;
            //コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            //リクエストメッセージを取得
            AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            //BOを作成
            SetupNewEquipMonitorBO resMessage = new SetupNewEquipMonitorBO();
            resMessage = (SetupNewEquipMonitorBO)req;

            //設備設定情報取得
            //遷移元判定フラグを取得
            int calledProcessId = resMessage.getCalledProcessId();

            // 監視状況表示画面から遷移した場合
            if (calledProcessId == SetupNewEquipMonitorBO.STTN_MONITOR_TERM) {

                if (MHH.isDebug()) {
                    MHH.debug("From:監視状況表示画面 設備設定情報取得");
                }

                //設定状況CDを取得
                int setCd = getStatusCd(conn, resMessage).getSetteiCd();
                //設定状況CDのセット
                resMessage.setSetteiCd(setCd);

                if (setCd == SetteiCdConstants.INDIVIDUAL) {
                    //設備設定情報取得
                    SelectSetupNewEquipMonitorInstEquipInfoSttnDAO infoDao
                        = new SelectSetupNewEquipMonitorInstEquipInfoSttnDAO(resMessage.getPersonalUserId());

                    result = infoDao.select(conn, resMessage).iterator();
                }

            // 監視区域表示（災対・情報表示・お客様監視）画面から遷移した場合
            } else if (calledProcessId == SetupNewEquipMonitorBO.AREA_MESR_INFO_CUST_TERM) {

                if (MHH.isDebug()) {
                    MHH.debug("From:監視区域表示 設備設定情報取得");
                }

                //設定状況CDを取得
                int setCd = getMesrStatusCd(conn, resMessage).getSetteiCd();
                //設定状況CDのセット
                resMessage.setSetteiCd(setCd);

                //OPC単位の取得範囲
                SelectSetupNewEquipMonitorOpsCheckDAO opsDao
                    = new SelectSetupNewEquipMonitorOpsCheckDAO(resMessage.getPersonalUserId());
                int opsRange = ((Integer)(((ArrayList)opsDao.select(conn, resMessage)).get(0))).intValue();

                if (opsRange != 0) {
                    // 通常運用中かつ、対向サイト参照時
                    if (!PublishingUtil.isSvreOpretion()
                            && (opsRange != resMessage.getOpcSbtCd()
                            || opsRange == (OpsSbtCdConstants.EAST + OpsSbtCdConstants.WEST))) {
                        // DBLINKフラグの更新
                        dblinkFlg = new Boolean(true);
                    }

                    if (!PublishingUtil.isSvreOpretion() && setCd == SetteiCdConstants.INDIVIDUAL) {
                            //設備設定情報取得
                            //通常運用時
                            SelectSetupNewEquipMonitorInstEquipInfoMesrNormalDAO infoDao
                                = new SelectSetupNewEquipMonitorInstEquipInfoMesrNormalDAO(
                                        resMessage.getPersonalUserId(), opsRange);
                            result = infoDao.select(conn, resMessage).iterator();

                    } else if (setCd == SetteiCdConstants.INDIVIDUAL) {
                        //激甚時
                        SelectSetupNewEquipMonitorInstEquipInfoMesrSvreDAO infoDao
                            = new SelectSetupNewEquipMonitorInstEquipInfoMesrSvreDAO(resMessage.getPersonalUserId());
                        result = infoDao.select(conn, resMessage).iterator();
                    }
                }
            }

            if (result != null) {
                while (result.hasNext()) {
                    resultList.add(result.next());
                }
            }

            //設備設定情報設定
            resMessage.setSetUpTableDetail(resultList);

            //返信用電文のセット
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);

            if (MHH.isDebug()) {
                MHH.debug("新設中設備監視設定表示画面初期情報取得処理応答電文" + resMessage.toString());
                MHH.debug("End  :" + FUNCTION_NAME);
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 設定状況CDを取得します。</p>
     * <p>[詳 細] ユーザ区分、端末管理ID(画面間パラメータ)をキーに新設中設備監視設定Enから取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param bo ビジネスオブジェクト
     * @return int 個別監視フラグ
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private SetupNewEquipMonitorBO getStatusCd(DBConnection conn, SetupNewEquipMonitorBO bo) throws SQLException {

        //メソッド戻り値用のビジネスオブジェクト
        SetupNewEquipMonitorBO resultbo = new SetupNewEquipMonitorBO();

        SelectClause selClause = new SelectClause();
        OrderByClause ordClause = new OrderByClause();
        HintClause hintClauseSel = new HintClause();
        selClause.clear();

        HashMap data = null;
        // 項目
        selClause.setDistinct(true);
        selClause.column("A_SETTEI_CD");

        // 処理実行
        //v2_2-20変更開始
        //Iterator it = SimpleSQLExecuter.select(conn, "E_SINSETU_KANSI", selClause, // 新設中設備監視設定En
        //                                       ordClause, hintClauseSel).iterator();
        Iterator it = SimpleSQLExecuter.select(conn, "E_SINSETU_KANSIS22", selClause, // 新設中設備監視設定En
                ordClause, hintClauseSel).iterator();
        //v2_2-20変更終了
        while (it.hasNext()) {
            data = (HashMap)it.next();
            resultbo.setSetteiCd(Integer.parseInt(data.get("A_SETTEI_CD").toString()));
        }
        if (MHH.isDebug()) {
            MHH.debug("設定状況CD: " + resultbo.getSetteiCd());
        }
        return resultbo;
    }

    /**
     * <p>[概 要] 設定状況CDを取得します。</p>
     * <p>[詳 細] ユーザ区分、端末管理ID(画面間パラメータ)をキーに対象設定用新設中設備監視設定Enから取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param bo ビジネスオブジェクト
     * @return int 個別監視フラグ
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private SetupNewEquipMonitorBO getMesrStatusCd(DBConnection conn, SetupNewEquipMonitorBO bo) throws SQLException {

        //メソッド戻り値用のビジネスオブジェクト
        SetupNewEquipMonitorBO resultbo = new SetupNewEquipMonitorBO();

        SelectClause selClause = new SelectClause();
        OrderByClause ordClause = new OrderByClause();
        HintClause hintClauseSel = new HintClause();
        WhereClause where = new WhereClause();
        selClause.clear();
        where.clear();

        HashMap data = null;

        // 項目
        selClause.setDistinct(true);
        selClause.column("A_SETTEI_CD");

        // 検索条件
        where.stringColumn("A_TERM_ID").equal(bo.getTermId());
        where.intColumn("A_USERKBN_CD").equal(bo.getUserKbnCd());

        // 処理実行
        //v2_2-20変更開始
        //Iterator it = SimpleSQLExecuter.select(conn, "E_TS_SIN_SET_KAN", selClause, // 対象設定用新設中設備監視設定En
        //                                       where, ordClause, hintClauseSel).iterator();
        Iterator it = SimpleSQLExecuter.select(conn, "E_TS_SIN_SET_KANS22", selClause, // 対象設定用新設中設備監視設定En
                                               where, ordClause, hintClauseSel).iterator();
        //v2_2-20変更終了
        while (it.hasNext()) {
            data = (HashMap)it.next();
            resultbo.setSetteiCd(Integer.parseInt(data.get("A_SETTEI_CD").toString()));
        }

        if (MHH.isDebug()) {
            MHH.debug("設定状況CD: " + resultbo.getSetteiCd());
        }

        return resultbo;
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
 * $Log: SetupNewEquipMonitorInitBC.java,v $
 * Revision 1.4  2017/06/26 09:19:55  chin
 * III-V1-5-1 変更 コーディング完了(DBLink復元)
 *
 */
