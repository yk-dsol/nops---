package jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.systemalarmmanage;

import java.sql.SQLException;
import java.sql.Time;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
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
import jp.co.ntt_f.ops.common.bizcomponent.alarm.SComAlarmTimerManageBO;
import jp.co.ntt_f.ops.common.bizcomponent.alarm.SComAlarmSetBC;
import jp.co.ntt_f.ops.common.bizcomponent.alarm.SComAlarmSetReqBO;
import jp.co.ntt_f.ops.common.bizcomponent.alarm.SComAlarmSetResBO;
import jp.co.ntt_f.ops.common.bizcomponent.alarm.SComSystemAlarmListBO;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractMonitoringBusinessComponent;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.alarmtimemanage.AlarmTimerSetBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.alarmtimemanage.AlarmTimerSetBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze.EditInfoAlarmBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze.SupportAlarmAnalyzeLogUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] アラーム管理機能ビジネスコンポーネントです。</p>
 * <p>[詳 細] 自動配信機能より受信した警報情報をもとにシステムのアラーム登録する。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/04/06 CWK2-0107SI4 対応。
 *            2006/04/18 CWK2-0052 SI4 バグ対応。
 *            2006/05/09 CWK2-0018SP 対応。
 *            2006/07/05 CWK2-0255PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 邊 煕福 初版
 * @author 2006/04/06 内海 淳 CWK2-0107SI4 対応
 * @author 2006/04/18 山中 泉 CWK2-0052 SI4 バグ修正
 * @author 2006/05/09 内海 淳 CWK2-0018SP 対応
 * @author 2006/07/05 内海 淳 CWK2-0255PT2 対応
 */
public class SystemAlarmManageBC extends AbstractMonitoringBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmManageBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "アラーム管理機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SystemAlarmManageBC.class);

    /**
     * クラスの名です。
     */
    private static final String CLASSNAME = "SystemAlarmManageBC";

    /**
     * 開始ログのメッセージ ID です。
     */
    private static final String START = "LZ00106";

    /**
     * 終了ログのメッセージ ID です。
     */
    private static final String END = "LZ00107";

    /**
     * データベース異常ログのメッセージ ID です。
     */
    private static final String ALMSBT = "1";

    /**
     * システムアラーム管理の登録ユーザＩＤです。
     */
    private static final String SYSTEM_USER_ID = "システム自動";

    // CWK2-0052 SI4 追加開始
    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHintComment(CLASSNAME);
    // CWK2-0052 SI4 追加終了


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SystemAlarmManageBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public SystemAlarmManageBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 業務処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        SupportAlarmAnalyzeLogUtil log = new SupportAlarmAnalyzeLogUtil();
        // 開始ログを出力する
        log.writeStartLog(context, FUNCTION_NAME, START, CLASSNAME);

        try {
            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            // 警報情報を受信した際に起動される。
            EditInfoAlarmBO editBo = (EditInfoAlarmBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

            // 警報分析から取得した警報情報の条件に該当する関連付け条件が
            // システムアラーム情報エンティティに存在した場合
            // アラーム設定追加エンティティを呼び出す。
            List lstResult = systemAlarmInfoCheck(context, conn, editBo);
            SComSystemAlarmListBO systemAlarmlistBo = null;

            if (lstResult != null) {
                if (MHH.isDebug()) {
                    MHH.debug("■■■システムアラーム情報登録処理");
                    MHH.debug("■■■lstResult.size = " + lstResult.size());
                }
                for (int i = 0; i < lstResult.size(); i++) {
                    systemAlarmlistBo = (SComSystemAlarmListBO)lstResult.get(i);

                    // アラーム設定登録を呼び出します。
                    SComAlarmSetReqBO sComAlarmBo = new SComAlarmSetReqBO();
                    sComAlarmBo.setAlmSbt(Integer.parseInt(ALMSBT));
                    sComAlarmBo.setAlmNm(systemAlarmlistBo.getAlmNm());
                    sComAlarmBo.setAlmKidoFlg(Integer.parseInt(systemAlarmlistBo.getAlmKidoFlg()));

                    sComAlarmBo.setSincyokuSCd(Integer.parseInt(systemAlarmlistBo.getSincyokuSCd()));
                    sComAlarmBo.setStEdSFlg(Integer.parseInt(systemAlarmlistBo.getStEdSFlg()));
                    sComAlarmBo.setSincyokuECd(Integer.parseInt(systemAlarmlistBo.getSincyokuECd()));
                    sComAlarmBo.setStEdEFlg(Integer.parseInt(systemAlarmlistBo.getStEdEFlg()));
                    sComAlarmBo.setKanniKidoMdt(startTimer("0000")); // タイマ起動日時
                    sComAlarmBo.setTuchiIntval(systemAlarmlistBo.getTuchiIntval());

                    sComAlarmBo.setTuchiMtm(startTimer(systemAlarmlistBo.getTuchiIntval()));
                    sComAlarmBo.setOrikaeFlg(Integer.parseInt(systemAlarmlistBo.getOrikaeFlg()));
                    sComAlarmBo.setTermTuchi(Integer.parseInt(systemAlarmlistBo.getTermTuchi()));
                    sComAlarmBo.setTuchiNm(systemAlarmlistBo.getTuchiNm());
                    //CWK2-0018SP 修正
                    //sComAlarmBo.setTaiouId(Long.parseLong(editBo.getTaiouId()));
                    sComAlarmBo.setTaiouId(editBo.getTaiouId());
                    sComAlarmBo.setUserId(SYSTEM_USER_ID);
                    sComAlarmBo.setKeihouCd(Integer.parseInt(systemAlarmlistBo.getKeihouCd()));       // 警報内容ＣＤ
                    sComAlarmBo.setKeihousbtCd(Integer.parseInt(systemAlarmlistBo.getKeihousbtCd())); // 警報種別ＣＤ
                    //CWK2-0255PT2 追加開始
                    sComAlarmBo.setKeihouSistCd(Integer.parseInt(systemAlarmlistBo.getKeihoSistCd()));
                    //CWK2-0255PT2 追加終了

                    if (MHH.isDebug()) {
                        MHH.debug("○○○警報内容ＣＤ" + systemAlarmlistBo.getKeihouCd());
                        MHH.debug("○○○警報種別ＣＤ" + systemAlarmlistBo.getKeihousbtCd());
                    }

                    // Boの格納
                    context.put(ICsMessage.REQUEST_MESSAGE_KEY, sComAlarmBo);

                    if (MHH.isDebug()) {
                        MHH.debug("■■■アラーム設定機能呼び出し");
                    }
                    SComAlarmSetBC sComAlarmSetBc = new SComAlarmSetBC(context);
                    sComAlarmSetBc.action();

                    SComAlarmSetResBO resBO = (SComAlarmSetResBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

                    // アラームタイマ管理機能を呼び出す。
                    if (MHH.isDebug()) {
                        MHH.debug("■■■アラームタイマ管理機能呼び出し");
                    }
                    AlarmTimerSetBO alarmTimerBo = new AlarmTimerSetBO(editBo);

                    alarmTimerBo.setAlmsId(Long.toString(resBO.getAlmsId()));
                    alarmTimerBo.setTuchiMtm(new Date(startTimer(systemAlarmlistBo.getTuchiIntval()).getTime()));
                    //CWK2-0018SP 修正
                    //alarmTimerBo.setTaiouId(editBo.getTaiouId());
                    alarmTimerBo.setTaiouId(Long.toString(editBo.getTaiouId()));

                    SComAlarmTimerManageBO alarmTimerManage = new SComAlarmTimerManageBO(alarmTimerBo);

                    alarmTimerManage.setAlmsId(alarmTimerBo.getAlmsId());                // アラーム設定ＩＤ
                    alarmTimerManage.setTuchiMtm(alarmTimerBo.getTuchiMtm());            // 通知時間
                    alarmTimerManage.setTaiouId(alarmTimerBo.getTaiouId());              // 対応基本ＩＤ
                    alarmTimerManage.setTuchiIntval(systemAlarmlistBo.getTuchiIntval()); // 通知間隔
                    alarmTimerManage.setOrikaeFlg(systemAlarmlistBo.getOrikaeFlg());     // 繰り返し有効フラグ

                    // Boの格納
                    context.put(ICsMessage.REQUEST_MESSAGE_KEY, alarmTimerManage);

                    AlarmTimerSetBC alarmTimer = new AlarmTimerSetBC(context);
                    alarmTimer.action();
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("■■■システムアラーム情報登録処理");
                    MHH.debug("■■■lstResult.size = null");
                }
            }

        } catch (SQLException e) {
            // 終了ログを出力する。
            log.writeEndLog(context, FUNCTION_NAME, END, CLASSNAME);
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // 終了ログを出力する。
        log.writeEndLog(context, FUNCTION_NAME, END, CLASSNAME);

    }

    /**
     * <p>[概 要] システムアラーム設定判定処理を実施する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 検索結果のBO
     * @throws SQLException  データベース異常場合
     */
    private List systemAlarmInfoCheck(
                BusinessComponentContext context,
                DBConnection conn, EditInfoAlarmBO bo)
            throws SQLException {

        SupportAlarmAnalyzeLogUtil log = new SupportAlarmAnalyzeLogUtil();
        // 開始ログを出力する
        log.writeStartLog(context, FUNCTION_NAME, START, "システムアラーム設定判定");

        // 警報分析から取得した警報情報の条件に該当する関連付け条件が
        // システムアラーム情報エンティティに存在するか判定
        // 条件を設定
        SComSystemAlarmListBO systemAlarmBo = new SComSystemAlarmListBO();
        //CWK2-0018SP 修正開始
        //systemAlarmBo.setKeihousbtCd(bo.getKeihousbtCd());
        //systemAlarmBo.setKeihouCd(bo.getKeihouCd());
        ////CWK2-0107SI4 修正
        ////systemAlarmBo.setKeisokuCd(bo.getKeisokuCd());
        //systemAlarmBo.setKeisokuCd(bo.getKeihouCd());
        //systemAlarmBo.setKeihoSistCd(bo.getKeihoSistCd());
        //systemAlarmBo.setSitenCd(bo.getSitenCd());
        //systemAlarmBo.setEigyoCd(bo.getEigyoCd());
        //systemAlarmBo.setScCd(bo.getScCd());
        //systemAlarmBo.setBillId(bo.getBillId());
        //systemAlarmBo.setSisnkaiCd(bo.getSisnkaiSoCd());
        systemAlarmBo.setKeihousbtCd(Integer.toString(bo.getKeihousbtCd()));
        systemAlarmBo.setKeihouCd(Integer.toString(bo.getKeihouCd()));
        systemAlarmBo.setKeisokuCd(Integer.toString(bo.getKeihouCd()));
        systemAlarmBo.setKeihoSistCd(Integer.toString(bo.getKeihoSistCd()));
        systemAlarmBo.setSitenCd(Integer.toString(bo.getSitenCd()));
        systemAlarmBo.setEigyoCd(Integer.toString(bo.getEigyoCd()));
        systemAlarmBo.setScCd(Integer.toString(bo.getScCd()));
        systemAlarmBo.setBillId(bo.getBillId());
        systemAlarmBo.setSisnkaiCd(Integer.toString(bo.getSisnkaiSoCd()));
        //CWK2-0018SP 修正終了

        // CWK2-0052 SI4 追加開始
        // 警報識別CDを設定する
        //CWK2-0018SP 修正
        //systemAlarmBo.setKeihoSibtCd(bo.getKeihoSibtCd());
        systemAlarmBo.setKeihoSibtCd(Integer.toString(bo.getKeihoSibtCd()));
        // 監視装置IDを設定する
        systemAlarmBo.setSotiId(bo.getSotiId());
        // 装置群、装置種別群CDを取得する
        // DB検索用部品
        SelectClause select   = new SelectClause();
        WhereClause where     = new WhereClause();
        HintClause hint       = new HintClause();
        // SELECT句
        select.column("A_SOTIGN_CD");
        select.column("A_SOTISBT_CD");
        // HINT句
        hint.setComment(HINT);
        // WHERE句
        //CWK2-0018SP 修正開始
        //where.stringColumn("A_KSOUCHI_RID").equal(Long.parseLong(bo.getKsouchiRid()));
        where.longColumn("A_KSOUCHI_RID").equal(bo.getKsouchiRid());
        where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);
        // SQL実行
        Iterator itl = SimpleSQLExecuter.select(conn, "E_SOTI", select, where, hint).iterator();
        while (itl.hasNext()) {
            // レコード情報取得
            Map record = (Map)itl.next();
            // 装置群CDを取得
            String sotignCd = String.valueOf(record.get("A_SOTIGN_CD"));
            systemAlarmBo.setSotignCd(sotignCd);
            // 装置種別群CDを取得
            String sotisbtCd = String.valueOf(record.get("A_SOTISBT_CD"));
            systemAlarmBo.setSotisbtCd(sotisbtCd);
        }
        // CWK2-0052 SI4 追加終了

        SystemAlarmListDAO systemAlarmDAO = new SystemAlarmListDAO();
        ArrayList result = (ArrayList)systemAlarmDAO.select(conn, systemAlarmBo);
        if (result.size() != 0) {
            if (MHH.isDebug()) {
                MHH.debug ("システムアラーム情報エンティティに存在します。");
            }
            // 終了ログを出力する。
            log.writeEndLog(context, FUNCTION_NAME, END, "システムアラーム設定判定");
            return result;

        } else {
            if (MHH.isDebug()) {
                MHH.debug ("システムアラーム情報エンティティに存在しない。");
            }
            // 終了ログを出力する。
            log.writeEndLog(context, FUNCTION_NAME, END, "システムアラーム設定判定");
            return null;
        }

    }

    /**
     * <p>[概 要] アラーム通知のタイマーを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param time 通知間隔 HHMM
     * @return 現在の時間＋通知間隔
     */
    private Time startTimer(String time) {

        Calendar cal = Calendar.getInstance();

        Time kanniKidoMdt = null;

        cal.set(Calendar.HOUR_OF_DAY, cal.get(Calendar.HOUR_OF_DAY) + Integer.parseInt(time.substring(0, 2)));
        cal.set(Calendar.MINUTE, cal.get(Calendar.MINUTE) + Integer.parseInt(time.substring(2, 4)));

        kanniKidoMdt = new Time(cal.getTimeInMillis());

        return kanniKidoMdt;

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
 * $Log: SystemAlarmManageBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
