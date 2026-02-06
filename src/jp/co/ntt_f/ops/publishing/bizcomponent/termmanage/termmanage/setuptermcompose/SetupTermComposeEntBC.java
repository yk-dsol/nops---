package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setuptermcompose;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
// CWK2-041 S後 削除行
//import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.KansipCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouKbnConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setuptermcompose.SetupTermComposeBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.ntt_f.ops.publishing.common.services.db.UpdateInitLoadKbnMonitorTermDAO;
import jp.co.ntt_f.ops.publishing.common.services.util.DRChangeExclusCtrlUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 端末構成設定登録処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/02/17 CWK2-0089 SI3 対応。
 *            2006/12/25 CWK2-0041 S後 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 木下 章子
 * @author 2006/2/17 瀧宮 善正 CWK2-0089 SI3 リソ－ス改善
 * @author 2006/12/22 鈴木 加奈 CWK2-0041 S後
 */
public final class SetupTermComposeEntBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupTermComposeEntBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_TERM_COMPOSE_ENT_BC";

    /**
     * 監視端末個別区域再構築フラグのコンテキスト格納時にキーです。
     */
    public static final String REMAKE_KTERM_KO_AREA_FLG_KEY = "REMAKE_KTERM_KO_AREA_FLG_KEY";

    /**
     * 初期ロード要求フラグのコンテキスト格納時にキーです。
     */
    public static final String INITIAL_LOADING_REQUEST_FLG_KEY = "INITIAL_LOADING_REQUEST_FLG_KEY";

    /**
     * 警報確認フラグ(ON)定数です。
     */
    private static final int ALARM_CONFIRM_ON = 1;

    /**
     * 警報確認フラグ(ON)定数です。
     */
    private static final int ALARM_CONFIRM_OFF = 0;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupTermComposeEntBC.class);

    /**
     * 端末グループIDです。
     */
    private long termGroupId  = 0;

    /**
     * 受信電文より受け取る監視警報区分の詳細行リストです。
     */
    private List monitorAlarmKbnList  = null;

    /**
     * 登録前の監視警報区分情報を保持するリストです。
     */
    private List befEntKkkList  = null;

    /**
     * 監視警報区分の詳細行ビジネスオブジェクトです。
     */
    private SetupTermComposeBO monotorAlarmKbnDetailBo  = null;

    /**
     * 新規/更新FLGです。 (新規:0 更新1)
     */
    private int insUpdFlg = 0;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SetupTermComposeEntBC(BusinessComponentContext context) {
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

        // 電文返信用BOの作成
        SetupTermComposeBO termComposeBo = new SetupTermComposeBO();
        try {
            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            termComposeBo = (SetupTermComposeBO)req;

            if (req != null) {
                termComposeBo.setUserId(req.getUserId());
            }

            // 激甚切替画面からの処理との排他制御をおこなうため、監視パターンＣＤが運用中かを確認します。
            // 運用中の場合は、EscapeBusinessComponentException がスローされます。
            DRChangeExclusCtrlUtil.checkUnyoKansipCd(
                    context,
                    termComposeBo,
                    termComposeBo.getMonitorPatternCd(),
                    DRChangeExclusCtrlUtil.UNYO_KANSIP_INSERT_ERR_MSG_ID);


            //端末グループIDを保持する
            termGroupId = termComposeBo.getTermGroupId();

            //新規以外の場合、新規/更新FLGを1にセットする
            if (termGroupId != 0) {
                insUpdFlg = 1;
            }

            // 更新の場合のみ、グループ名称重複チェック
            if (insUpdFlg != 0) {
                checkTermGNm(conn, context, termComposeBo);
            }

            // 個別監視しているかチェックする。
            boolean isIndividual = isIndividual(conn, termComposeBo);
            if (MHH.isDebug()) {
                MHH.debug("個別監視フラグ:" + isIndividual);
            }

            if (isIndividual) {

                if (MHH.isDebug()) {
                    MHH.debug("監視パターンＣＤのチェック:" + termComposeBo.getMonitorPatternCd());
                }
                Set initLoadFlgTermSet = new TreeSet();
                // 親画面が監視状況表示画面の場合
                if (termComposeBo.getMonitorPatternCd() == null
                    || termComposeBo.getMonitorPatternCd().equals(KansipCdConstants.USINGPATTERN)) {

                    // 監視警報区分を比較して全初期ロード対象の端末情報を取得します。
                    initLoadFlgTermSet = getInitLoadTermKnsKeiKbn(conn, context, termComposeBo);

                    context.put(REMAKE_KTERM_KO_AREA_FLG_KEY, new Boolean(true));
                    context.put(INITIAL_LOADING_REQUEST_FLG_KEY, new Boolean(true));

                // 親画面が監視パターン設定画面の場合
                } else {
                    // 追加された端末
                    initLoadFlgTermSet.addAll(getTermManageIdList(termComposeBo.getAddTermList()));
                    // 削除された端末
                    initLoadFlgTermSet.addAll(termComposeBo.getDeleteTermList());

                    if (!initLoadFlgTermSet.isEmpty()) {
                        context.put(REMAKE_KTERM_KO_AREA_FLG_KEY, new Boolean(true));
                        context.put(INITIAL_LOADING_REQUEST_FLG_KEY, new Boolean(true));
                    }
                }

                // 変更のあった端末の初期ロードフラグを更新します。
                updateInitLoadFlg(conn, req.getPersonalUserId(), initLoadFlgTermSet);

            }

            WhereClause where = new WhereClause();
            where.clear();

            //監視パターン修正フラグ更新
            if (termComposeBo.getMonitorPatternCd() != null) {
                if (termComposeBo.getMonitorPatternCd().equals(KansipCdConstants.USINGPATTERN)) {
                    //監視パターンCDが"0"の場合のみ、監視パターンを更新する。
                    UpdateClause updClause = new UpdateClause();
                    HintClause hintClauseUpd = new HintClause();
                    where.clear();
                    updClause.clear();
                    hintClauseUpd.clear();
                    hintClauseUpd.setComment(DBUtil.createUpdHintComment(this.getClass().getName()));
                    updClause.intColumn("A_KANSIP_HENKO_FLG").setValue(1);                         //パターン修正区分
                    updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                    updClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getPersonalUserId());
                    where.stringColumn("A_KANSIP_CD").equal(termComposeBo.getMonitorPatternCd());  //監視パターンCD

                    //UPDATE
                    SimpleSQLExecuter.update(conn, "E_KANSI_PTN", updClause, where, hintClauseUpd, true);
                }
            }

            //監視パターンより、名称が登録されているレコードを取得する。
            List alarmPatternList = new ArrayList();          //名称が登録されている監視パターンのリスト
            SelectSetupTermComposePtnCdDAO checkEntryDao
                     = new SelectSetupTermComposePtnCdDAO(req.getPersonalUserId());
            alarmPatternList = (List)checkEntryDao.select(conn, termComposeBo);

            //パターン1件を処理するBO
            SetupTermComposeBO alarmPatternBo = new SetupTermComposeBO();

            //端末グループの登録/更新処理
            if (termGroupId == 0) {

                //新規の場合、端末グループに登録する
                InsertClause insClause = new InsertClause();
                HintClause hintClauseIns = new HintClause();
                insClause.clear();
                hintClauseIns.clear();
                hintClauseIns.setComment(DBUtil.createUpdHintComment(this.getClass().getName()));

                //登録するカラムをセット
                termGroupId = OracleSequenceGenerator.nextLongValue(conn, "A_TERM_GID_SEQ");
                insClause.longColumn("A_TERM_GID").setValue(termGroupId);
                insClause.stringColumn("A_TERM_GNM").setValue(termComposeBo.getTermGroupName());
                insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                insClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getPersonalUserId());

                //INSERT
                SimpleSQLExecuter.insert(conn, "E_TERM_GRP", insClause, hintClauseIns);
                //シーケンスより取得した値を、端末グループIDとして戻り電文にセット
                termComposeBo.setTermGroupId(termGroupId);

                if (MHH.isDebug()) {
                    MHH.debug("SETUP_TERM_COMPOSE_ENTRY BC:端末グループID:" + termComposeBo.getTermGroupId());
                }

                //監視パターンのレコード数分、監視パターン管理を登録する。
                for (int alarmPatternNum = 0; alarmPatternNum < alarmPatternList.size(); alarmPatternNum++) {
                    insClause.clear();
                    hintClauseIns.clear();
                    hintClauseIns.setComment(DBUtil.createUpdHintComment(this.getClass().getName()));

                    alarmPatternBo = (SetupTermComposeBO)alarmPatternList.get(alarmPatternNum);
                    //登録するカラムをセット
                    insClause.stringColumn("A_KANSIP_CD").setValue(alarmPatternBo.getMonitorPatternCd()); //監視パターンCD
                    insClause.longColumn("A_TERM_GID").setValue(termGroupId);                              //端末グループID
                    insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                    insClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getPersonalUserId());

                    //INSERT
                    SimpleSQLExecuter.insert(conn, "E_KANSI_PTN_M", insClause, hintClauseIns);
                }

            } else {
                //端末名称が変更されたとき、端末名称を更新
                UpdateClause updClause = new UpdateClause();
                HintClause hintClauseUpd = new HintClause();
                where.clear();
                updClause.clear();
                hintClauseUpd.clear();
                hintClauseUpd.setComment(DBUtil.createUpdHintComment(this.getClass().getName()));

                updClause.stringColumn("A_TERM_GNM").setValue(termComposeBo.getTermGroupName());  //端末グループ名称
                updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();                        //更新年月日
                updClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getPersonalUserId());              //更新者

                where.longColumn("A_TERM_GID").equal(termComposeBo.getTermGroupId());              //端末グループID

                //UPDATE
                SimpleSQLExecuter.update(conn, "E_TERM_GRP", updClause, where, hintClauseUpd, true);
            }

            if (MHH.isDebug()) {
                MHH.debug("SETUP_TERM_COMPOSE_ENTRY BC:監視警報区分  他パターンに反映  前");
            }

            //新規の場合、監視警報区分に他パターン分を登録(警報確認FLGは今回登録情報をミラーリングしてセット)
            if (insUpdFlg == 0) {
                InsertClause insClause = new InsertClause();
                HintClause hintClauseIns = new HintClause();
                insClause.clear();
                hintClauseIns.clear();
                hintClauseIns.setComment(DBUtil.createUpdHintComment(this.getClass().getName()));

                //詳細行のリストをワークにセット
                monitorAlarmKbnList = new ArrayList();
                monitorAlarmKbnList = termComposeBo.getTermTableDetail();
                monotorAlarmKbnDetailBo = new SetupTermComposeBO();

                //監視パターンに名称が登録されている分ループ
                for (int detailNum = 0; detailNum < monitorAlarmKbnList.size(); detailNum++) {
                    //詳細行の一行をワークにセット
                    monotorAlarmKbnDetailBo = (SetupTermComposeBO)monitorAlarmKbnList.get(detailNum);
                    for (int patternNum = 0; patternNum < alarmPatternList.size(); patternNum++) {
                        //監視パターンより取得した監視パターンCDがセットされたBOを取得
                        alarmPatternBo = (SetupTermComposeBO)alarmPatternList.get(patternNum);
                        //警報区分の数分(3)登録する。
                        for (int num = 0; num < 3; num++) {
                            insClause.clear();
                            hintClauseIns.clear();
                            hintClauseIns.setComment(DBUtil.createUpdHintComment(this.getClass().getName()));

                            //監視警報区分ID
                            insClause.longColumn("A_K_KEIHO_KBN_ID")
                               .setValue(OracleSequenceGenerator.nextLongValue(conn, "A_K_KEIHO_KBN_ID_SEQ"));
                            //監視パターンCD
                            insClause.stringColumn("A_KANSIP_CD").setValue(alarmPatternBo.getMonitorPatternCd());
                            //端末グループID
                            insClause.longColumn("A_TERM_GID").setValue(termGroupId);
                            //端末ID
                            insClause.stringColumn("A_TERM_ID").setValue(monotorAlarmKbnDetailBo.getTermManageId());

                            switch(num) {
                            case 0:     //警報区分CD(故障)
                                insClause.intColumn("A_KEIHOU_KBN").setValue(KeihouKbnConstants.TROUBLE);
                                insClause.intColumn("A_KEIHO_KAKUNIN_FLG")
                                    .setValue(monotorAlarmKbnDetailBo.getAlarmKindCdTrbl());      //警報確認FLG
                                break;
                            case 1:     //警報区分CD(停電)
                                insClause.intColumn("A_KEIHOU_KBN").setValue(KeihouKbnConstants.POWER_FAILURE);
                                insClause.intColumn("A_KEIHO_KAKUNIN_FLG")
                                    .setValue(monotorAlarmKbnDetailBo.getAlarmKindCdPowerfail()); //警報確認FLG
                                break;
                            case 2:    //警報区分CD(通信異常)
                                insClause.intColumn("A_KEIHOU_KBN").setValue(KeihouKbnConstants.COMM_TROUBLE);
                                insClause.intColumn("A_KEIHO_KAKUNIN_FLG")
                                    .setValue(monotorAlarmKbnDetailBo.getAlarmKindCdCommTrbl());  //警報確認FLG
                                break;
                            default:
                                break;
                            }

                            insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                            insClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getPersonalUserId());
                            //INSERT
                            SimpleSQLExecuter.insert(conn, "E_KNS_KEI_KBN", insClause, hintClauseIns);
                        }
                    }
                }
            //新規以外の場合、他パターンに業務統合として登録する。
            } else {
                //追加された監視警報区分を、他パターンに反映する。
                List addTermList = termComposeBo.getAddTermList();
                SetupTermComposeBO addTermBo = new SetupTermComposeBO();
                //追加する端末分ループ
                for (int addTermNum = 0; addTermNum < addTermList.size(); addTermNum++) {
                    //登録する端末を1件取り出す
                    addTermBo = (SetupTermComposeBO)addTermList.get(addTermNum);

                    //監視パターンに名称が登録されている分ループ
                    for (int patternNum = 0; patternNum < alarmPatternList.size(); patternNum++) {
                        //監視パターンより取得した監視パターンCDがセットされたBOを取得
                        alarmPatternBo = (SetupTermComposeBO)alarmPatternList.get(patternNum);
                        //監視警報区分Enに、故障、停電、通信異常の３レコードを追加する
                        for (int alarmNum = 0; alarmNum < 3; alarmNum++) {
                            //新規の場合、端末グループに登録する
                            InsertClause insClause = new InsertClause();
                            HintClause hintClauseIns = new HintClause();
                            insClause.clear();
                            hintClauseIns.clear();
                            hintClauseIns.setComment(DBUtil.createUpdHintComment(this.getClass().getName()));

                            //監視警報区分IDをセット
                            insClause.longColumn("A_K_KEIHO_KBN_ID")
                                .setValue(OracleSequenceGenerator.nextLongValue(conn, "A_K_KEIHO_KBN_ID_SEQ"));
                            //監視パターンCDをセット
                            insClause.stringColumn("A_KANSIP_CD").setValue(alarmPatternBo.getMonitorPatternCd());
                            //端末グループIDをセット
                            insClause.longColumn("A_TERM_GID").setValue(termGroupId);
                            //端末管理IDをセット
                            insClause.stringColumn("A_TERM_ID").setValue(addTermBo.getTermManageId());

                            switch(alarmNum) {
                                case 0:
                                    insClause.intColumn("A_KEIHOU_KBN").setValue(1);       //警報区分CD(故障)
                                    break;
                                case 1:
                                    insClause.intColumn("A_KEIHOU_KBN").setValue(3);       //警報区分CD(停電)
                                    break;
                                case 2:
                                    insClause.intColumn("A_KEIHOU_KBN").setValue(4);       //警報区分CD(通信異常)
                                    break;
                                default:
                                    break;
                            }

                            insClause.intColumn("A_KEIHO_KAKUNIN_FLG").setValue(ALARM_CONFIRM_OFF); //警報確認FLG
                            insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                            insClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getPersonalUserId());

                            //INSERT
                            SimpleSQLExecuter.insert(conn, "E_KNS_KEI_KBN", insClause, hintClauseIns);
                        }
                    }
                }
            }


            if (MHH.isDebug()) {
                MHH.debug("SETUP_TERM_COMPOSE_ENTRY BC:削除された監視警報区分を、他パターンに反映する  前");
            }

            //削除された監視警報区分を、他パターンに反映する。
            for (int delNum = 0; delNum < termComposeBo.getDeleteTermList().size(); delNum++) {
                HintClause hintClauseUpd = new HintClause();
                where.clear();
                hintClauseUpd.clear();
                hintClauseUpd.setComment(DBUtil.createUpdHintComment(this.getClass().getName()));

                //条件(端末管理ID)
                where.stringColumn("A_TERM_ID").equal((String)termComposeBo.getDeleteTermList().get(delNum));

                //DELETE
                SimpleSQLExecuter.delete(conn, "E_KNS_KEI_KBN", where, hintClauseUpd);
            }

            if (MHH.isDebug()) {
                MHH.debug("SETUP_TERM_COMPOSE_ENTRY BC:削除された監視警報区分を、他パターンに反映する  後");
            }

            //登録対象の監視警報区分の削除
            HintClause hintClauseDel = new HintClause();
            where.clear();
            hintClauseDel.clear();
            hintClauseDel.setComment(DBUtil.createUpdHintComment(this.getClass().getName()));

            //条件(監視パターンCD,端末グループID)
            where.stringColumn("A_KANSIP_CD").equal(termComposeBo.getMonitorPatternCd());
            where.longColumn("A_TERM_GID").equal(termComposeBo.getTermGroupId());

            //DELETE
            SimpleSQLExecuter.delete(conn, "E_KNS_KEI_KBN", where, hintClauseDel);

            if (MHH.isDebug()) {
                MHH.debug("SETUP_TERM_COMPOSE_ENTRY BC:監視警報区分の登録  前");
            }

            //監視警報区分の登録
            InsertClause insClause = new InsertClause();
            HintClause hintClauseIns = new HintClause();
            insClause.clear();
            hintClauseIns.clear();
            hintClauseIns.setComment(DBUtil.createUpdHintComment(this.getClass().getName()));

            //詳細行のリストをワークにセット
            monitorAlarmKbnList = new ArrayList();
            monitorAlarmKbnList = termComposeBo.getTermTableDetail();
            monotorAlarmKbnDetailBo = new SetupTermComposeBO();

            for (int detailNum = 0; detailNum < monitorAlarmKbnList.size(); detailNum++) {
                //詳細行の一行をワークにセット
                monotorAlarmKbnDetailBo = (SetupTermComposeBO)monitorAlarmKbnList.get(detailNum);
                //警報区分の数分(3)登録する。
                for (int num = 0; num < 3; num++) {
                    insClause.clear();
                    hintClauseIns.clear();
                    hintClauseIns.setComment(DBUtil.createUpdHintComment(this.getClass().getName()));

                    //登録するカラムをセット
                    insClause.longColumn("A_K_KEIHO_KBN_ID")
                       .setValue(OracleSequenceGenerator.nextLongValue(conn, "A_K_KEIHO_KBN_ID_SEQ"));  //監視警報区分ID
                    insClause.stringColumn("A_KANSIP_CD").setValue(termComposeBo.getMonitorPatternCd());     //監視パターンCD
                    insClause.longColumn("A_TERM_GID").setValue(termGroupId);                                 //端末グループID
                    insClause.stringColumn("A_TERM_ID").setValue(monotorAlarmKbnDetailBo.getTermManageId()); //端末ID

                    switch(num) {
                    case 0:     //警報区分CD(故障)
                        insClause.intColumn("A_KEIHOU_KBN").setValue(KeihouKbnConstants.TROUBLE);
                        insClause.intColumn("A_KEIHO_KAKUNIN_FLG")
                            .setValue(monotorAlarmKbnDetailBo.getAlarmKindCdTrbl());      //警報確認FLG
                        break;
                    case 1:     //警報区分CD(停電)
                        insClause.intColumn("A_KEIHOU_KBN").setValue(KeihouKbnConstants.POWER_FAILURE);
                        insClause.intColumn("A_KEIHO_KAKUNIN_FLG")
                            .setValue(monotorAlarmKbnDetailBo.getAlarmKindCdPowerfail()); //警報確認FLG
                        break;
                    case 2:    //警報区分CD(通信異常)
                        insClause.intColumn("A_KEIHOU_KBN").setValue(KeihouKbnConstants.COMM_TROUBLE);
                        insClause.intColumn("A_KEIHO_KAKUNIN_FLG")
                            .setValue(monotorAlarmKbnDetailBo.getAlarmKindCdCommTrbl());  //警報確認FLG
                        break;
                    default:
                        break;
                    }

                    insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                    insClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getPersonalUserId());
                    if (MHH.isDebug()) {
                        MHH.debug("SETUP_TERM_COMPOSE_ENTRY BC:監視警報区分の登録  中");
                    }
                    //INSERT
                    SimpleSQLExecuter.insert(conn, "E_KNS_KEI_KBN", insClause, hintClauseIns);
                }
            }

            if (MHH.isDebug()) {
                MHH.debug("SETUP_TERM_COMPOSE_ENTRY BC:監視警報区分の登録  後");
            }


            //端末グループ情報のセット
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, termComposeBo);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] ビジネスオブジェクトリストより端末管理ＩＤリストに変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param boList ビジネスオブジェクトリスト
     * @return 端末管理ＩＤリスト
     */
    private List getTermManageIdList (List boList) {

        Iterator itr = boList.iterator();
        List termManageIdList = new ArrayList();
        while (itr.hasNext()) {
            termManageIdList.add(((SetupTermComposeBO)itr.next()).getTermManageId());
        }

        return termManageIdList;
    }

    /**
     * <p>[概 要] 個別監視か基本監視かを判定します。</p>
     * <p>[詳 細] 監視パターンＣＤ、端末グループＩＤをキーに監視区域を検索します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param bo ビジネスオブジェクト
     * @return 個別監視なら true, 基本監視なら false
     * @throws BusinessComponentException SQLエラー
     */
    private boolean isIndividual (DBConnection conn, SetupTermComposeBO bo)
                                                    throws BusinessComponentException {

        // 端末グループに所属する端末の個別監視フラグの取得
        SelectSetupTermComposeIndividualDAO dao = new SelectSetupTermComposeIndividualDAO(bo.getPersonalUserId());

        Iterator itr;
        try {
            itr = dao.select(conn, bo).iterator();
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // CWK2-0041 S後 修正開始
        //int kansiFlg = 0;

        //while (itr.hasNext()) {
        //    kansiFlg = ((Integer)itr.next()).intValue();
        //}

        //return kansiFlg == KansiFlagConstants.INDIVIDUAL;

        int individualCnt = 0;
        while (itr.hasNext()) {
            individualCnt = ((Integer)itr.next()).intValue();
        }

        return individualCnt > 0;
        // CWK2-0041 S後 修正終了
    }


    /**
     * <p>[概 要] 監視警報区分テーブルを比較して、全初期ロード対象の端末情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn   コネクション
     * @param context 共有オブジェクト格納オブジェクト
     * @param termComposeBo 端末構成設定画面のCS間メッセージ
     * @return 端末情報
     * @throws BusinessComponentException SQLエラー
     */
    private Set getInitLoadTermKnsKeiKbn(
            DBConnection conn, BusinessComponentContext context, SetupTermComposeBO termComposeBo)
                                                  throws BusinessComponentException {

        // 変更のあった端末ＩＤ（初期ロードフラグ更新対象）を格納します。
        Set initLoadFlgTermSet = new TreeSet();

        //新規の場合、警報確認FLGがONの端末に初期ロード区分FLGをセットする
        if (termGroupId == 0) {
            if (MHH.isDebug()) {
                MHH.debug("初期ロード区分新規:" + termComposeBo.toString());
            }

            for (int i = 0; i < termComposeBo.getTermTableDetail().size(); i++) {
                //１端末情報を取得
                SetupTermComposeBO bo = (SetupTermComposeBO)termComposeBo.getTermTableDetail().get(i);
                //故障のフラグがONの場合、端末管理IDを登録前情報と比較する
                if (bo.getAlarmKindCdTrbl() == 1) {
                    initLoadFlgTermSet.add(bo.getTermManageId().trim());
                } else if (bo.getAlarmKindCdPowerfail() == 1) {
                    initLoadFlgTermSet.add(bo.getTermManageId().trim());
                } else if (bo.getAlarmKindCdCommTrbl() == 1) {
                    initLoadFlgTermSet.add(bo.getTermManageId().trim());
                }
            }
        //新規以外の場合、登録前と登録後の警報確認FLGの付いている端末管理IDを比較し、
        //異なる場合、端末管理Enの初期ロード区分FLGをセットする。
        } else {
            //登録前の監視警報区分情報を取得する。
            SelectSetupTermComposeKnsKeiKbnDAO befEntKkkDao
                = new SelectSetupTermComposeKnsKeiKbnDAO(termComposeBo.getPersonalUserId());

            try {
                befEntKkkList = (List)befEntKkkDao.select(conn, termComposeBo);
            } catch (SQLException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            }

            if (MHH.isDebug()) {
                MHH.debug("初期ロード区分追加:" + termComposeBo.toString());
                MHH.debug("前情報リスト:" + befEntKkkList);
            }
            //登録する端末に変更があるかどうかを比較する
            for (int i = 0; i < termComposeBo.getTermTableDetail().size(); i++) {
                //１端末情報を取得
                SetupTermComposeBO bo = (SetupTermComposeBO)termComposeBo.getTermTableDetail().get(i);
                //故障のフラグがONの場合、端末管理IDを登録前情報と比較する
                if (bo.getAlarmKindCdTrbl() == 1) {
                    if (!bo.getTermManageId().trim().equals(befEntKkkList.get(0).toString().trim())) {

                        if (MHH.isDebug()) {
                            MHH.debug("故障：" + bo.getTermManageId() +  ":" + befEntKkkList.get(0).toString());
                        }
                        //端末管理更新処理
                        initLoadFlgTermSet.add(bo.getTermManageId().trim());
                        if (befEntKkkList.size() != 0) {
                            //新規作成時には登録しない
                            initLoadFlgTermSet.add(befEntKkkList.get(0).toString().trim());
                        }
                    }
                }
                if (bo.getAlarmKindCdPowerfail() == 1) {
                    if (!bo.getTermManageId().trim().equals(befEntKkkList.get(1).toString().trim())) {
                        if (MHH.isDebug()) {
                            MHH.debug("停電：" + bo.getTermManageId() +  ":" + befEntKkkList.get(1).toString());
                        }
                        //端末管理更新処理
                        initLoadFlgTermSet.add(bo.getTermManageId().trim());
                        if (befEntKkkList.size() != 0) {
                            //新規作成時には登録しない
                            initLoadFlgTermSet.add(befEntKkkList.get(1).toString().trim());
                        }
                    }
                }
                if (bo.getAlarmKindCdCommTrbl() == 1) {
                    if (!bo.getTermManageId().trim().equals(befEntKkkList.get(2).toString().trim())) {
                        if (MHH.isDebug()) {
                            MHH.debug("通信異常：" + bo.getTermManageId() +  ":" + befEntKkkList.get(2).toString());
                        }
                        //端末管理更新処理
                        initLoadFlgTermSet.add(bo.getTermManageId().trim());
                        if (befEntKkkList.size() != 0) {
                            //新規作成時には登録しない
                            initLoadFlgTermSet.add(befEntKkkList.get(2).toString().trim());
                        }
                    }
                }
            }
        }

        return initLoadFlgTermSet;

    }

    /**
     * <p>[概 要] 端末グループ名称の重複チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn   コネクション
     * @param context 共有オブジェクト格納オブジェクト
     * @param termComposeBo 端末構成設定画面のCS間メッセージ
     * @throws BusinessComponentException SQLエラー
     * @throws EscapeBusinessComponentException 端末グループ名称が重複していた場合
     */
    private void checkTermGNm(
            DBConnection conn, BusinessComponentContext context, SetupTermComposeBO termComposeBo)
                                                  throws BusinessComponentException, EscapeBusinessComponentException {

        //グループ名称重複チェック
        int count = 0;
        WhereClause where = new WhereClause();
        HintClause hintClauseSel = new HintClause();
        where.clear();
        hintClauseSel.clear();

        hintClauseSel.setComment(DBUtil.createUpdHintComment(this.getClass().getName()));

        if (MHH.isDebug()) {
            MHH.debug("端末グループ名称の重複チェックを行います。");
            MHH.debug("登録BC :端末グループID:" + termComposeBo.getTermGroupId());
        }
        //条件(端末グループ名称)
        where.stringColumn("A_TERM_GNM").equal(termComposeBo.getTermGroupName());
        where.longColumn("A_TERM_GID").notEqual(termComposeBo.getTermGroupId());
        try {
            //SELECT COUNT
            count = SimpleSQLExecuter.selectCount(conn, "E_TERM_GRP", where, hintClauseSel);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }


        //端末グループ名称が重複していた場合、重複エラー
        if (count > 0) {
            //エラー電文
            termComposeBo.setDialogMessageId("CB05003");
            termComposeBo.setDialogMessage(MessageHandlerUtil.getMessage("CB05003"));
            termComposeBo.setProcessResult(ProcessResultConstants.ERROR);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, termComposeBo);

            throw new EscapeBusinessComponentException();
        }

    }

    /**
     * <p>[概 要] 端末管理Enの、初期ロードフラグを更新する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn   コネクション
     * @param userId ユーザーID
     * @param termId 端末管理IDリスト
     * @throws BusinessComponentException SQLエラー
     */
    private void updateInitLoadFlg(DBConnection conn, String userId, Set termId)
                                                  throws BusinessComponentException {


        if (termId.isEmpty()) {
            if (MHH.isDebug()) {
                MHH.debug("全初期ロード対象の端末はありませんでした。");
            }
            return;
        }
        if (MHH.isDebug()) {
            MHH.debug("全初期ロード対象の端末：" + termId.toString() + "の初期ロードフラグを更新します。");
        }

        // 監視端末、統制措置者端末ユーザ用 初期ロードフラグ更新処理
        UpdateInitLoadKbnMonitorTermDAO updateDao =
            new UpdateInitLoadKbnMonitorTermDAO(FUNCTION_NAME, userId);

        Iterator itr = termId.iterator();

        //CWK2-0089 SI3 修正開始
//        while (itr.hasNext()) {

//            TerminalBO param = new TerminalBO();
//            param.setRecUpdateId(userId);                // ユーザＩＤ
//            param.setTermId((String)itr.next());    // 端末管理ＩＤ

//            try {
//                //UPDATE(端末管理)
//                updateDao.update(conn, param, true);
//            } catch (SQLException e) {
//                throw new BusinessComponentException(e.getMessage(), e);
//            }
//        }

        try {

            while (itr.hasNext()) {

                TerminalBO param = new TerminalBO();
                param.setRecUpdateId(userId);                // ユーザＩＤ
                param.setTermId((String)itr.next());    // 端末管理ＩＤ

                //UPDATE(端末管理)
                updateDao.update(conn, param, true);
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        //CWK2-0089 SI3 修正終了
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
 * $Log: SetupTermComposeEntBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
