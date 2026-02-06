package jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.common;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Iterator;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.TaiouYusenCdConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応基本の存在チェックを行います。</p>
 * <p>[詳 細] 警報IDから対応基本の存在チェックを行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/25  CWK2-00193 SI4 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 * @author 2006/04/25 辻本 雅章 CWK2-0193 SI4 バグ修正
 */
public class SupportBasicExistCheckBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportBasicExistCheckBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名を格納します。
     */
    private static final String FUNCTION_NAME = "対応基本存在チェックBC";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SupportBasicExistCheckBC.class);

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment("SupportBasicExistCheckBC");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public SupportBasicExistCheckBC(BusinessComponentContext componentContext) {
        super(componentContext);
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


        // リクエストBOを宣言します。
        SupportBasicExistCheckBO bo
        = (SupportBasicExistCheckBO)context.get(SupportBasicExistCheckBO.PARAM_KEY);

        try {
            if (bo.getKeihoId() != NullValueConstants.LONG_NULL) {

                /*
                 * 警報ＩＤが存在する場合、
                 * 対応基本存在チェックメイン処理を実行する。
                 */
                // コネクションの取得をします。
                DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

                /*
                 * 対応優先ＣＤを特定するための情報を警報履歴から取得する。
                 */
                // 簡易SQL
                SelectClause select = new SelectClause();
                WhereClause where = new WhereClause();
                HintClause hint = new HintClause();
                Map keihoResultRecord = null;

                // SELECT文の項目
                select.column("A_KEIHOUSBT_CD");
                select.column("A_KHAFU_DT");
                select.column("A_KEIHO_SIST_CD");
                select.column("A_SOTI_ID");
                // CWK2-0193 SI4 修正開始（警報識別CD取得の追加）
                // 警報識別CD
                select.column("A_KEIHO_SIBT_CD");
                // CWK2-0193 SI4 修正終了

                // ヒント句
                hint.setComment(HINT_SEL);

                // 検索条件
                where.longColumn("A_KEIHO_ID").equal(bo.getKeihoId());

                //SQL文を発行
                Iterator keihoResult = SimpleSQLExecuter.select(conn, "E_KEIHOR", select, where, hint).iterator();
                if (keihoResult.hasNext()) {
                    // 検索結果あり
                    keihoResultRecord = (Map) keihoResult.next();
                    /*
                     * 対応優先度の決定
                     */
                    if (MHH.isDebug()) {
                        MHH.debug("対応優先度ＣＤを設定します。");
                    }
                    // 結果レコード
                    // 警報識別詳細CD
                    int keihouSistCd = ((BigDecimal)keihoResultRecord.get("A_KEIHO_SIST_CD")).intValue();
                    // 警報種別CD
                    int keihouSbtCd = ((BigDecimal)keihoResultRecord.get("A_KEIHOUSBT_CD")).intValue();
                    // 警報発生日
                    Timestamp keihouHatuDt = ((Timestamp)keihoResultRecord.get("A_KHAFU_DT"));
                    // 監視装置ID
                    String sotiId = (String)keihoResultRecord.get("A_SOTI_ID");
                    // CWK2-0193 SI4 修正開始（警報識別CD取得の追加）
                    // 警報識別CD
                    int keihoSibtCd = ((BigDecimal)keihoResultRecord.get("A_KEIHO_SIBT_CD")).intValue();
                    // CWK2-0193 SI4 修正終了
                    // 対応優先CD 初期値は「一般」とする
                    int taiouYusenCd = TaiouYusenCdConstants.GENERAL;

                    // CWK2-0193 SI4 修正開始
//                    // 対応優先度CDの設定
//                    if (keihouSistCd == KeihoSistCdConstants.MAINTENANCE_MAX
//                            || keihouSistCd == KeihoSistCdConstants.MAINTENANCE_MIN) {
//                        // 対応優先度を「保全」に設定
//                        taiouYusenCd = TaiouYusenCdConstants.PRESERVATION;
//
//                    } else if (keihouSbtCd == KeihouSbtCdConstants.US
//                            && (keihouSistCd == KeihoSistCdConstants.MONITOR_MAX
//                                    || keihouSistCd == KeihoSistCdConstants.MONITOR_MIN)) {
//                        // 対応優先度を「一般」に設定
//                        taiouYusenCd = TaiouYusenCdConstants.GENERAL;
//
//                    } else if (keihouSbtCd == KeihouSbtCdConstants.SMJ
//                            || keihouSbtCd == KeihouSbtCdConstants.POWER_FAILURE) {
//                        // 対応優先度を「重要」に設定
//                        taiouYusenCd = TaiouYusenCdConstants.IMPORTANT;
//                    }
                    if (KeihoSibtCdConstants.MEAS_THRESHOLD == keihoSibtCd
                            && (KeihoSistCdConstants.MAINTENANCE_MAX == keihouSistCd
                                || KeihoSistCdConstants.MAINTENANCE_MIN == keihouSistCd)) {
                        // 保全（保全ＵＳしきい値警報の時）を表します。
                        taiouYusenCd = TaiouYusenCdConstants.PRESERVATION;
                    } else if (KeihouSbtCdConstants.SMJ == keihouSbtCd
                            ||  KeihouSbtCdConstants.POWER_FAILURE== keihouSbtCd) {
                        // 重要（停電警報、ＳＭＪ）を表します。
                        taiouYusenCd = TaiouYusenCdConstants.IMPORTANT;
                    }
                    // CWK2-0193 SI4 修正終了

                    if (MHH.isDebug()) {
                        MHH.debug("対応優先度ＣＤは" + taiouYusenCd + "です。");
                    }

                    /*
                     * 対応基本ＩＤの検索
                     */
                    // 対応優先度をもとにして対応基本の存在チェックを行う
                    SupportBasicIdGetDAO taiouGetDao = new SupportBasicIdGetDAO(bo.getUserId());
                    // 検索条件ＢＯの作成
                    SupportBasicIdGetBO taiouGetBo = new SupportBasicIdGetBO();
                    taiouGetBo.setTaiouYusendo(taiouYusenCd);
                    taiouGetBo.setHatuDt(keihouHatuDt);
                    taiouGetBo.setBillId(bo.getBillId());
                    if (bo.getSotiId() == null || bo.getSotiId().equals("")) {
                        taiouGetBo.setSotiId(sotiId);
                    } else {
                        taiouGetBo.setSotiId(bo.getSotiId());
                    }
                    taiouGetBo.setKeihoSbtCd(keihouSbtCd);

                    // SQL文を発行し検索結果リストに追加します。
                    Iterator itl = taiouGetDao.select(conn, taiouGetBo).iterator();
                    if (itl.hasNext()) {
                        // 検索結果が存在する場合
                        bo.setTaiouId(((Long)itl.next()).longValue());
                    } else {
                        // 検索結果なしの場合
                        bo.setTaiouId(NullValueConstants.LONG_NULL);
                    }
                } else {
                    /*
                     * 指定された警報ＩＤに紐付くレコードが警報履歴に存在しない場合、
                     * 対応基本存在チェックは実行しない。
                     */
                    if (MHH.isDebug()) {
                        MHH.debug("指定された警報ＩＤに紐付くレコードが警報履歴に存在しません。");
                    }
                    bo.setTaiouId(NullValueConstants.LONG_NULL);
                }
            } else {
                /*
                 * 警報ＩＤが存在しない場合、
                 * 対応基本存在チェックは実行しない。
                 */
                if (MHH.isDebug()) {
                    MHH.debug("警報ＩＤがありません。対応基本存在チェックを終了します。");
                }
                bo.setTaiouId(NullValueConstants.LONG_NULL);
            }

        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);

        } finally {
            context.put(SupportBasicExistCheckBO.PARAM_KEY, bo);
        }
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + " ###### 処理開始 #####");
            MHH.debug("req:" + context.get(SupportBasicExistCheckBO.PARAM_KEY));
        }
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug("res:" + context.get(SupportBasicExistCheckBO.PARAM_KEY));
            MHH.debug(getFunctionName() + " ###### 処理終了 #####");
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
 * $Log: SupportBasicExistCheckBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
