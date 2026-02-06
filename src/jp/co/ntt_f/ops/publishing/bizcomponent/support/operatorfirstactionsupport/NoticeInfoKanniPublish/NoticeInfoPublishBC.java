package jp.co.ntt_f.ops.publishing.bizcomponent.support.operatorfirstactionsupport.NoticeInfoKanniPublish;

import java.sql.SQLException;
import java.sql.Timestamp;
//CW32-0438SI 追加開始
import java.text.ParsePosition;
//CW32-0438SI 追加終了
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
//CW32-0438SI 削除開始
//import java.util.Date;
//CW32-0438SI 削除終了
import java.util.List;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.EventHistoryUtil;
import jp.co.ntt_f.ops.message.cs.common.NoticeInfoPublishBO;
import jp.co.ntt_f.ops.message.cs.common.NoticeInfoPublishListBO;
import jp.co.ntt_f.ops.common.bizcomponent.eventhistory.EventHistoryManageBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] アラーム配信処理を実行します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2008/01/19 v3_2-35 新規
 *            2008/04/01 CW32-0418SI 修正
 *            2008/04/05 CW32-0443SI 修正
 *            2008/04/09 CW32-0438SI 修正</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/19 宮澤 宇寛 初版
 * @author 2008/04/01 宮澤 宇寛 CW32-0418SI 修正
 * @author 2008/04/05 宮澤 宇寛 CW32-0443SI 修正
 * @author 2008/04/09 宮澤 宇寛 CW32-0438SI 修正
 */
public final class NoticeInfoPublishBC extends AbstractJudgePublishTermBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NoticeInfoPublishBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(NoticeInfoPublishBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "アラーム・簡易しきい値配信機能";

    /**
     * 実行機能IDです。
     */
    private static final String FUNCTION_ID = "M0501";

    /**
     * イベント操作登録情報へ登録するユーザIDの定数です。
     */
    private static final String USER_ID = "システム自動";

    /**
     * イベント操作登録情報へ登録する個人ユーザIDの定数です。
     */
    private static final String PERSONAL_USER_ID = "システム自動";

    /**
     * イベント操作登録情報へ登録する個人氏名（漢字）の定数です。
     */
    private static final String USER_NM = "システム自動";

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD =
                                  "INDEX(E_ALM_TAISYO_MGT E_ALM_TAISYO_MGT_P) <ks:NoticeInfoPublishBC.java:upd>";
    /**
     * ヒント句 (DELETE) です。
     */
    private static final String HINT_DEL =
                                  "INDEX(E_ALM_TAISYO_MGT E_ALM_TAISYO_MGT_P) <ks:NoticeInfoPublishBC.java:del>";
    /**
     * 更新するテーブルです。
     */
    private static final String UPD_TABLE = "E_ALM_TAISYO_MGT";

    /**
     * 削除するテーブルです。
     */
    private static final String DEL_TABLE = "E_ALM_TAISYO_MGT";

    /**
     * カラム（通知日時）です。
     */
    private static final String ALM_THCHI_TIME = "A_ALM_THCHI_TIME";

    /**
     * カラム（レコード更新者）です。
     */
    private static final String REC_UPDATE_ID = "A_REC_UPDATE_ID";

    /**
     * カラム（レコード更新日時）です。
     */
    private static final String REC_TIMESTAMP = "A_REC_TIMESTAMP";

    /**
     * カラム（アラーム対象警報管理ＩＤ）です。
     */
    private static final String ALM_TAISYO_ID = "A_ALM_TAISYO_ID";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public NoticeInfoPublishBC(BusinessComponentContext context) {
        super();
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

        // 検索処理を実行するDAOオブジェクトです。
        AbstractSelectDAO dao = null;
        // 状態変化対象の警報情報を格納します。
        ArrayList targetList = null;

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 開始");
        }

        //コンテキストから、ＤＢコネクションとアラーム配信要求電文を取得する。
        NoticeInfoPublishBO msg
            = (NoticeInfoPublishBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
        ArrayList noticeList = (ArrayList)msg.getNoticeInfoPublishList();
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();

        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

        //配信先決定処理のBO生成
        PublishingDecideInputBO publishDecideBo = new PublishingDecideInputBO();
        NoticeInfoPublishListBO noticeInfoPublishListBo = (NoticeInfoPublishListBO)noticeList.get(0);

        //配信先決定処理入力情報を設定する。
        String strHostIpAddress = getHostIpAddress(); //IPアドレス取得処理呼び出し
        publishDecideBo.setBillId(noticeInfoPublishListBo.getBillID()); //ビルＩＤ
        publishDecideBo.setTermGroupId(msg.getTermGID()); //端末グループＩＤ
        publishDecideBo.setKtermSbt(msg.getTermTuchi()); //通知端末種別ＣＤ
        publishDecideBo.setSenderIpAddress(strHostIpAddress); //自ホストＩＰアドレス
        publishDecideBo.setOpcSbtCd(msg.getOpcSbtCd()); //東西OPC識別

        if (MHH.isDebug()) {
            MHH.debug("配信先決定処理入力情報" + publishDecideBo.toString());
        }
        //配信先端末決定処理（Ｓ）を呼び出す。
        ArrayList result = (ArrayList)publishingTermDecide(conn, publishDecideBo);

        //配信先端末リストが０件の場合
        if (result.isEmpty()) {

            if (MHH.isDebug()) {
                MHH.debug("配信先端末リストが０件のため当処理を終了する");
            }

            //当処理を終了する。
            return;
        }

        //アラーム対象警報管理ＩＤ
        long[] taisyoId = new long[noticeList.size()];

        //配信先端末リストが１件以上の場合
        //アラーム通知配信要求電文の繰り返し通知間隔が設定されていない（０分）場合
        if (msg.getNoticeIntv() == 0) {
            try {
                for (int i = 0; i < noticeList.size(); i++) {

                    //警報リストから１件分のアラーム対象警報情報を取得する。
                    NoticeInfoPublishListBO noticeInfo = (NoticeInfoPublishListBO)noticeList.get(i);

                    //WHERE句のINに設定する条件を配列に追加する
                    taisyoId[i] = noticeInfo.getTaisyoID();
                }

                //SimpleSQLExecuterの前処理
                // ヒント句の設定
                HintClause hintClauseDel = new HintClause();
                hintClauseDel.clear();
                hintClauseDel.setComment(HINT_DEL);

                //WHERE句の設定
                WhereClause where = new WhereClause();
                where.clear();

                //アラーム対象警報管理ＩＤ配列を設定
                where.longColumn(ALM_TAISYO_ID).in(taisyoId);
                //削除件数
                int retDel = 0;

                //アラーム対象警報管理Enからアラーム対象警報情報を削除する。
                retDel = SimpleSQLExecuter.delete(conn, DEL_TABLE, where, hintClauseDel);

                if (MHH.isDebug()) {
                    MHH.debug("アラーム対象警報管理En 削除件数[" + retDel + "]");
                }

            } catch (SQLException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            }
        //アラーム通知配信要求電文の繰り返し通知間隔が設定されている（１分以上）の場合
        } else {
            try {

                //更新件数カウンタ
                int cnt = 0;

                //CW32-0438SI 変更開始
                //通知日時：システム日時＋アラーム配信要求電文・繰り返し通知間隔
                //Timestamp notifyDate = systemDateAdd(msg.getNoticeIntv());

                // 日付のフォーマット型を作成
                SimpleDateFormat format = new SimpleDateFormat("yyyyMMddHHmmss");
                format.setLenient(false);

                //通知日時を日付フォーマットにする
                format.parse(format.format(msg.getNoticeTime()), new ParsePosition(0));
                Calendar calendar = format.getCalendar();

                //通知日時に繰り返し通知間隔をプラスする
                calendar.add(Calendar.MINUTE, msg.getNoticeIntv());
                Timestamp notifyDate = new Timestamp(calendar.getTimeInMillis());

                if (MHH.isDebug()) {
                    MHH.debug("通知日時⇒" + notifyDate);
                }
                //CW32-0438SI 変更終了

                for (int i = 0; i < noticeList.size(); i++) {

                    //警報リストから１件分のアラーム対象警報情報を取得する。
                    NoticeInfoPublishListBO noticeInfo = (NoticeInfoPublishListBO)noticeList.get(i);
                    NoticeResultInputBO noticeResultInputBo = new NoticeResultInputBO();

                    //・アラーム対象警報管理ＩＤ：アラーム配信要求電文・アラーム対象警報管理ＩＤ
                    noticeResultInputBo.setTaisyoID(noticeInfo.getTaisyoID());

                    //通知日時設定
                    noticeResultInputBo.setnotifyDate(notifyDate);

                    //SimpleSQLExecuterの前処理
                    // 更新値
                    UpdateClause updClause = new UpdateClause();
                    WhereClause where = new WhereClause();

                    // ヒント句の設定
                    HintClause hintClauseUpd = new HintClause();
                    hintClauseUpd.clear();
                    hintClauseUpd.setComment(HINT_UPD);

                    //初期化
                    updClause.clear();
                    where.clear();

                    //レコード更新日時
                    updClause.timestampColumn(REC_TIMESTAMP).setSysdate();

                    //レコード更新者
                    updClause.stringColumn(REC_UPDATE_ID).setValue(FUNCTION_ID);

                    //通知日時
                    updClause.timestampColumn(ALM_THCHI_TIME).setValue(noticeResultInputBo.getnotifyDate());

                    // 検索条件
                    //アラーム対象警報管理ＩＤ
                    where.longColumn(ALM_TAISYO_ID).equal(noticeInfo.getTaisyoID());

                    //更新件数
                    int retUpd = 0;
                    //アラーム対象警報管理Enの通知日時を更新する。
                    retUpd = SimpleSQLExecuter.updateWait(conn, UPD_TABLE, updClause, where, hintClauseUpd);

                    if (retUpd > 0) {
                        cnt++;
                    }
                }

                if (MHH.isDebug()) {
                    MHH.debug("アラーム対象警報Enの通知日時 更新件数[" + cnt + "]");
                }
            } catch (SQLException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            }
        }
        //配信先端末リストの件数分以下の処理を行う。
        List eventHistoryList = new ArrayList();
        for (int i = 0; i < result.size(); i++) {

            //イベント操作登録情報生成
            EventHistoryManageBO eventBo = new EventHistoryManageBO();
            //配信先端末情報生成
            PublishingTerminalBO publishTermBo = (PublishingTerminalBO)result.get(i);

            eventBo.setMessageId(NoticeInfoPublishBO.MESSAGE_ID);  //電文ID
            eventBo.setOpcSbtCd(msg.getOpcSbtCd());                //東西OPC識別CD
            eventBo.setUserId(USER_ID);                            //ユーザID
            eventBo.setPersonalUserId(PERSONAL_USER_ID);           //個人ユーザID
            eventBo.setPersonalUserName(USER_NM);                  //個人氏名（漢字）
            eventBo.setTermId(publishTermBo.getTermId());          //端末管理ID

            //CW32-0418SI 変更開始
            //eventBo.setUserKbnCd(publishTermBo.getKtermSbt());     //監視端末種別CD
            eventBo.setUserKbnCd(publishTermBo.getUserKbnCd());     //ユーザ区分CD
            //CW32-0418SI 変更終了

            eventBo.setSenderFunctionId(FUNCTION_ID);              //送信元機能ID
            eventBo.setSenderFunctionName(FUNCTION_NAME);          //送信元機能名

            //CW32-0418SI 変更開始
            //eventBo.setSenderIpAddress(strHostIpAddress);          //自ホストIPアドレス
            eventBo.setSenderIpAddress
                (publishTermBo.getTermIpAddress());                //監視端末ＩＰアドレス
            //CW32-0418SI 変更終了

            eventBo.setItemNumId
                (EventHistoryManageBO.ITEMNUMID_OTHER);            //項番ID
            eventBo.setEventContentsValues
                (new String[]{msg.getAlarmNM()});                 //内容置換文字列
            eventHistoryList.add(eventBo);
        }

        if (MHH.isDebug()) {
            MHH.debug("イベント操作登録情報[" + eventHistoryList.toString() + "]");
        }

            //イベント登録処理実行
            EventHistoryUtil.addEventHistory(eventHistoryList);

            //電文配信処理実施
            publishSendMessage(msg, result, noticeList);

    }

    /**
     * <p>[概 要] 電文配信処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param msg 配信要求電文
     * @param result 配信先端末リスト
     * @param noticeList アラーム配信電文警報情報
     * @throws EscapeBusinessComponentException 配信結果0件の場合
     */
    private void publishSendMessage(NoticeInfoPublishBO msg, ArrayList result,
            ArrayList noticeList) throws EscapeBusinessComponentException  {

        //アラーム配信電文設定(設定先)
        NoticeInfoPublishBO noticePublishBo = new NoticeInfoPublishBO();
        //自ホストＩＰアドレス
        String strHostIpAddress = getHostIpAddress();
        //電文ヘッダ項目
        noticePublishBo.setMessageId(NoticeInfoPublishBO.MESSAGE_ID);            //電文ＩＤ
        noticePublishBo.setOpcSbtCd(msg.getOpcSbtCd());                          //東西ＯＰＣ識別ＣＤ
        noticePublishBo.setSenderFunctionId(FUNCTION_ID);                        //送信元機能ＩＤ
        noticePublishBo.setSenderFunctionName(FUNCTION_NAME);                    //送信元機能名
        noticePublishBo.setSenderIpAddress(strHostIpAddress);                    //送信元ＩＰアドレス
        noticePublishBo.setAlarmID(msg.getAlarmID());                            //アラームＩＤ
        noticePublishBo.setAlarmNM(msg.getAlarmNM());                            //アラーム名称
        noticePublishBo.setNoticeTime(msg.getNoticeTime());                      //通知日時
        noticePublishBo.setNoticeIntv(msg.getNoticeIntv());                      //繰り返し通知間隔
        noticePublishBo.setContactSaki(msg.getContactSaki());                    //連絡先
        noticePublishBo.setNotifyContents(msg.getNotifyContents());              //通知内容
        noticePublishBo.setTermGID(msg.getTermGID());                            //端末グループＩＤ
        noticePublishBo.setTermTuchi(msg.getTermTuchi());                        //通知端末種別ＣＤ

        //アラーム配信要求電文の件数分設定する
        for (int i = 0; i < noticeList.size(); i++) {

            //アラーム配信要求電文(設定元)
            NoticeInfoPublishListBO noticeInfo = (NoticeInfoPublishListBO)noticeList.get(i);

            //アラーム配信電文設定(設定先)
            NoticeInfoPublishListBO noticePublishListBo = new NoticeInfoPublishListBO();

            noticePublishListBo.setTaisyoID(noticeInfo.getTaisyoID());        //アラーム対象警報管理ＩＤ
            noticePublishListBo.setKeihoID(noticeInfo.getKeihoID());          //警報ＩＤ
            noticePublishListBo.setEigyoCD(noticeInfo.getEigyoCD());          //県域支店ＣＤ
            noticePublishListBo.setEigyoNM(noticeInfo.getEigyoNM());          //県域支店名称
            noticePublishListBo.setScCD(noticeInfo.getScCD());                //サービスセンタＣＤ
            noticePublishListBo.setScNM(noticeInfo.getScNM());                //サービスセンタ名称
            noticePublishListBo.setBillID(noticeInfo.getBillID());            //ビルＩＤ
            noticePublishListBo.setBillNM(noticeInfo.getBillNM());            //ビル名称
            noticePublishListBo.setBillKNM(noticeInfo.getBillKNM());          //ビル読み仮名称
            noticePublishListBo.setBillRank(noticeInfo.getBillRank());        //ビルランク記号
            noticePublishListBo.setBillsisanNM(noticeInfo.getBillsisanNM());  //ビル資産管理会社名称
            noticePublishListBo.setBillTokui(noticeInfo.getBillTokui());      //ビル特異情報有無
            noticePublishListBo.setFloorCD(noticeInfo.getFloorCD());          //設置フロアＣＤ
            noticePublishListBo.setFloorNM(noticeInfo.getFloorNM());          //設置フロア名称
            noticePublishListBo.setKikiCD(noticeInfo.getKikiCD());            //機器品名ＣＤ
            //CW32-0443SI 追加開始
            noticePublishListBo.setSotiID(noticeInfo.getSotiID());            //監視装置ID
            //CW32-0443SI 追加終了
            noticePublishListBo.setSotinameCOM(noticeInfo.getSotinameCOM());  //監視装置名称（共有）
            noticePublishListBo.setSotiName(noticeInfo.getSotiName());        //監視装置名称（個別）
            noticePublishListBo.setGoKi(noticeInfo.getGoKi());                //号器
            noticePublishListBo.setSotisisanNM(noticeInfo.getSotisisanNM());  //装置資産管理会社名称
            noticePublishListBo.setSotiTokui(noticeInfo.getSotiTokui());      //装置特異情報有無
            noticePublishListBo.setKeihousbtCD(noticeInfo.getKeihousbtCD());  //警報種別ＣＤ
            noticePublishListBo.setKeihousbtNM(noticeInfo.getKeihousbtNM());  //警報種別名称
            noticePublishListBo.setKeihouCD(noticeInfo.getKeihouCD());        //警報内容ＣＤ
            noticePublishListBo.setKeihouNM(noticeInfo.getKeihouNM());        //警報内容名称
            noticePublishListBo.setKeihoTokui(noticeInfo.getKeihoTokui());    //警報特異情報有無
            noticePublishListBo.setNoticeTime(noticeInfo.getNoticeTime());    //通知日時

            noticePublishBo.addNoticeInfoPublishList(noticePublishListBo);
        }

        if (MHH.isDebug()) {
            MHH.debug("電文ID[" + noticePublishBo.getMessageId().toString() + "]");
            MHH.debug("東西OPC識別[" + noticePublishBo.getOpcSbtCd() + "]");
            MHH.debug("送信元機能ＩＤ[" + noticePublishBo.getSenderFunctionId().toString() + "]");
            MHH.debug("送信元機能名[" + noticePublishBo.getSenderFunctionName().toString() + "]");
            MHH.debug("送信元IPアドレス[" + noticePublishBo.getSenderIpAddress().toString() + "]");
            MHH.debug("アラーム配信電文[" + noticePublishBo.toString() + "]");
        }

        //配信先端末リストの件数分以下の処理を行う。
        int deliverdCount = 0;
        for (int i = 0; i < result.size(); i++) {

            //配信先端末リストから１件分の配信先端末情報を取得する。
            PublishingTerminalBO publishTermInfo = (PublishingTerminalBO)result.get(i);

            //アラーム配信電文のクライアントＩＤに配信先端末情報の端末管理ＩＤを設定する。
            noticePublishBo.setClientId(publishTermInfo.getTermId());

            try {
                // 配信実行
                sendSpecificTerminal(publishTermInfo.getTermId(), noticePublishBo);

                // 配信成功数更新
                deliverdCount++;

                if (MHH.isDebug()) {
                    MHH.debug("端末管理ID[" + noticePublishBo.getClientId() + "] への配信に成功しました。");
                }
            } catch (EscapeBusinessComponentException e) {
            //異常終了の場合
                continue;
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("配信成功回数⇒" + deliverdCount + "回");
        }

        //配信成功数フラグが０の場合
        if (deliverdCount == 0) {

            //例外を呼び元にスローする。
            throw new EscapeBusinessComponentException();
        }

        //当処理を終了する。
        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 終了");
        }
    }

    ///**
    // * <p>[概 要] 指定された分をシステム時間に足します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <p>[履 歴] 2008/04/05 CW32-0438SI 削除</p>
    // * @param minute　分
    // * @return システム日付＋分
    // */
    //protected Timestamp systemDateAdd(int minute) {
    //
    //    // 現在日時取得
    //    Calendar tuchinowTime = Calendar.getInstance();
    //    // 日付のフォーマット型を作成
    //    SimpleDateFormat format = new SimpleDateFormat("yyyyMMddHHmmss");
    //    format.setLenient(false);
    //
    //    if (MHH.isDebug()) {
    //        MHH.debug("現在日時⇒" + (Date)tuchinowTime.getTime());
    //    }
    //
    //    //次回通知開始時間を取得し、現在日時の分に足しこむ
    //    tuchinowTime.add(Calendar.MINUTE, minute);
    //    // フォーマット形式を変換
    //    Date tuchiTimeDate = tuchinowTime.getTime();
    //    Timestamp tuchiTime = new Timestamp(tuchiTimeDate.getTime());
    //
    //    if (MHH.isDebug()) {
    //        MHH.debug("通知日時⇒" + tuchiTimeDate);
    //    }
    //
    //    return tuchiTime;
    //}
}
/*
 * $Log: NoticeInfoPublishBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
