package jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.cs.common.SComMonitorCooperDataBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] コンボボックス連動処理においてコードと名称を得するビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平野 学
 */
public class SComSupportGeneralDataGetBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComSupportGeneralDataGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名を格納し、返却します。
     */
    private static final String FUNCTION_NAME = "コンボボックス連動処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SComSupportGeneralDataGetBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public SComSupportGeneralDataGetBC(BusinessComponentContext componentContext) {
        super(componentContext);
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

    /**
     * <p>[概 要] 監視装置情報検索を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug("SComSupportGeneralDataGetBC#doMain is CALLED");
        }
        try {
            // パラメータの取得
            SComSupportGeneralDataGetBO req = (SComSupportGeneralDataGetBO) context
                    .get(ICsMessage.REQUEST_MESSAGE_KEY);
            if (MHH.isDebug()) {
                MHH.debug("req:" + req.toString());
            }

            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // このビジネスコンポーネントからの返却用BOの作成
            SComSupportGeneralDataGetBO res = new SComSupportGeneralDataGetBO(req);
            res.setMode(req.getMode());

            if (MHH.isDebug()) {
                MHH.debug("res:" + res.toString());
            }

            String mode = Integer.toString(req.getMode());

            Collection result = getComboSource(conn, mode);
            for (Iterator it = result.iterator(); it.hasNext();) {
                HashMap row = (HashMap) it.next();
                String code = (String) row.get("CODE");
                String name = (String) row.get("NAME");
                if (MHH.isDebug()) {
                    MHH.debug("CODE=" + code + ",NAME=" + name);
                }
                res.addResult(row);
            }

            // BusinessComponentContextにBOを登録します。
            if (MHH.isDebug()) {
                MHH.debug("SComSupportGeneralDataGetBC#doMain:res=" + res.toString());
            }
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

    }

    /**
     * <p>[概 要] プルダウンメニューのデータソースとなるコードと値の組み合わせを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn オブジェクト
     * @param mode 取得モード
     * @return 結果の詰まったコレクション
     * @throws SQLException DBアクセス失敗時
     */
    private Collection getComboSource(DBConnection conn, String mode) throws SQLException {

        // SimpleSQLExecuterからの戻り値を格納するCollection
        Collection sqlResult = null;

        // このメソッドからの戻り値
        ArrayList result = new ArrayList();

        // 検索対象テーブル名
        String tableName = null;
        // コードが格納されているカラム名
        String codeColumn = null;
        // 値が格納されているカラム名
        String nameColumn = null;

        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        OrderByClause ordClause = new OrderByClause();
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(DBUtil.createSelHintComment("SComSupportGeneralDataGetBC"));

        if (mode.equals(SComMonitorCooperDataBO.MODE_SUPPORT_CLASSIFICATION)) { //対応分類
            tableName = "E_TAIO_BUNRUI";
            codeColumn = "A_TAIOUBUNRUI_CD";
            nameColumn = "A_TAIOUBUNRUI_NM";

        } else if (mode.equals(SComMonitorCooperDataBO.MODE_BLACKOUT_CAUSE)) { //停電原因
            tableName = "E_TIDEN_GAIN";
            codeColumn = "A_TIDEN_GEIN_CD";
            nameColumn = "A_TIDEN_GEIN";
            // 停電原因が「0：（初期値）」のものは検索対象に含めない
            where.intColumn("A_TIDEN_GEIN_CD").notEqual(0);
        } else if (mode.equals(SComMonitorCooperDataBO.MODE_INFO_DIVISION)) { //情報区分
            tableName = "E_JOHOKBN";
            codeColumn = "A_JOHOKBN_CD";
            nameColumn = "A_JOHOKBN_NM";

        } else if (mode.equals(SComMonitorCooperDataBO.MODE_0REPORT_CONTACT)) { //０報連絡
            tableName = "E_ZEROHOU";
            codeColumn = "A_ZEROHOU_CD";
            nameColumn = "A_ZEROHOU_NM";

        } else if (mode.equals(SComMonitorCooperDataBO.MODE_ELECTRIC_POWER_COMPANY_CONTACT)) { //電力会社連絡
            tableName = "E_REN_DEN";
            codeColumn = "A_REN_DEN_CD";
            nameColumn = "A_REN_DEN_NM";

        } else if (mode.equals(SComMonitorCooperDataBO.MODE_HASTEN_DEMAND)) { //駆付要請
            tableName = "E_KAKETUKE_RE";
            codeColumn = "A_KAKETUKE_RE_CD";
            nameColumn = "A_KAKETUKE_RE_NM";
            if (MHH.isDebug()) {
                MHH.debug("##駆付要請##");
            }
        } else if (mode.equals(SComMonitorCooperDataBO.MODE_HASTEN)) { //駆付
            tableName = "E_KAKETUKE";
            codeColumn = "A_KAKETUKE_CD";
            nameColumn = "A_KAKETUKE_NM";
            if (MHH.isDebug()) {
                MHH.debug("##駆付##");
            }
        } else if (mode.equals(SComMonitorCooperDataBO.MODE_REPAIR_MEASURE)) { //修理・措置
            tableName = "E_SYUURI";
            codeColumn = "A_SYUURI_CD";
            nameColumn = "A_SYUURI_NM";

        } else if (mode.equals(SComMonitorCooperDataBO.MODE_END_REPORT_CONTACT)) { //終報連絡
            tableName = "E_REN_END";
            codeColumn = "A_REN_END_CD";
            nameColumn = "A_REN_END_NM";

        } else if (mode.equals(SComMonitorCooperDataBO.MODE_LAST_INSPECT)) { //最終検査
            tableName = "E_EKNSA";
            codeColumn = "A_EKNSA_CD";
            nameColumn = "A_EKNSA_NM";

        } else if (mode.equals(SComMonitorCooperDataBO.MODE_ASSETS_CONTROL_CAMPANY)) { //資産管理会社
            tableName = "E_SISNKAI";
            codeColumn = "A_SISNKAI_CD";
            nameColumn = "A_SISNKAI_NM";
            where.bigDecimalColumn("A_GENYOU_FLG").equal(new BigDecimal(1));

        } else if (mode.equals(SComMonitorCooperDataBO.MODE_ASSETS_CONTROL_ENTERPRISE)) { //資産管理事業所
            tableName = "E_SISNJGSH";
            codeColumn = "A_SISNJGSH_CD";
            nameColumn = "A_SISNJGSH_NM";
            where.bigDecimalColumn("A_GENYOU_FLG").equal(new BigDecimal(1));

        } else if (mode.equals(SComMonitorCooperDataBO.MODE_SC_TRACKING_OVER)) { //ＳＣ引継
            tableName = "E_MULTIPURP_CODE";
            codeColumn = "A_CODE_PROP";
            nameColumn = "A_CODE_PROP_NM";
            where.stringColumn("A_MULTCODE_ID").equal("003005");

        } else if (mode.equals(SComMonitorCooperDataBO.MODE_JOHO_SBT)) { //情報種別
            tableName = "E_JOHOSBT";
            codeColumn = "A_JOHOSBT_CD";
            nameColumn = "A_JOHOSBT_NM";
            ordClause.column("A_JOHOSBT_CD").asc();

        } else if (mode.equals(SComMonitorCooperDataBO.MODE_TAIOU_YUSEN)) { //対応優先
            tableName = "E_TAIYO_YSEN";
            codeColumn = "A_TAIOU_YUSEN_CD";
            nameColumn = "A_TAIOU_YUSEN_NM";
            ordClause.column("A_TAIOU_YUSEN_CD").asc();

        } else if (mode.equals(SComMonitorCooperDataBO.MODE_KEIHOU_SBT)) { //警報種別
            tableName = "E_KEIHOUSBT";
            codeColumn = "A_KEIHOUSBT_CD";
            nameColumn = "A_KEIHOUSBT_NM";
            ordClause.column("A_KEIHOUSBT_CD").asc();
        } else if (mode.equals(SComMonitorCooperDataBO.MODE_TAIOU_JYOUTAI)) { //対応状態
            tableName = "E_MULTIPURP_CODE";
            codeColumn = "A_CODE_PROP";
            nameColumn = "A_CODE_PROP_NM";
            where.stringColumn("A_MULTCODE_ID").equal("003017");
        }
        // 抽出するカラムを設定
        selClause.column(codeColumn);
        selClause.column(nameColumn);
        if (MHH.isDebug()) {
            MHH.debug("SELECT " + selClause.getColumnList());
        }
        // SQL実行
        sqlResult = SimpleSQLExecuter.select(conn, tableName, selClause, where, ordClause, hintClauseSel);

        // 結果１レコード分をHashMapにセット
        for (Iterator it = sqlResult.iterator(); it.hasNext();) {
            HashMap row = (HashMap) it.next();

            row.put(SComSupportGeneralDataGetBO.KEY_MODE, mode);
            row.put(SComSupportGeneralDataGetBO.KEY_CODE, ((Object) row.get(codeColumn)).toString());
            row.put(SComSupportGeneralDataGetBO.KEY_VALUE, (String) row.get(nameColumn));

            if (MHH.isDebug()) {
                MHH.debug("mode=" + mode + "," + codeColumn + "=" + ((Object) row.get(codeColumn)).toString()
                        + "," + nameColumn + "=" + (String) row.get(nameColumn));
            }

            // このメソッドからの戻り値に追加
            result.add(row);
        }
        return result;
    }
}

/*
 * $Log: SComSupportGeneralDataGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
