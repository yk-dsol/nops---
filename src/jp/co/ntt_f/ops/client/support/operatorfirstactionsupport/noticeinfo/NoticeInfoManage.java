package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.noticeinfo;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KanniThrhldNoticeKindConstants;
import jp.co.ntt_f.ops.message.cs.common.KanniThrhldPublishBO;
import jp.co.ntt_f.ops.message.cs.common.NoticeInfoPublishBO;
import jp.co.ntt_f.ops.message.cs.common.NoticeInfoPublishListBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] アラーム通知/簡易しきい値通知を管理します。</p>
 * <p>[詳 細] アラーム通知画面の抑制を行います。
 *            アラーム通知画面は必ずこのクラスを経由して呼び出す必要があります。
 *            アラーム通知画面終了時に、必ずこのクラスの終了メソッドを呼び出す必要があります。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/10  v3_2-35 新規。
 *            2008/04/08  CW32-0441SI 修正。</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/10 方 頴慧 初版
 * @author 2008/04/08 方 頴慧  CW32-0441SI 修正
 */
public final class NoticeInfoManage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NoticeInfoManage.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "M080100";

    /**
     * 機能名称です。
     */
    private static final String FUNCTION_NAME = "アラーム通知画面機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(NoticeInfoManage.class);

    /**
     *  アラーム通知の画面間パラメータです。
     */
    private NoticeKnniCommonInfo comInfo = null;

    /**
     *  端末アラーム通知電文です。
     */
    private NoticeInfoPublishBO alarmBO = null;

    /**
     *  端末アラーム通知電文付け警報情報です。
     */
    private NoticeInfoPublishListBO detailBo = null;

    /**
     *  端末簡易しきい値通知電文です。
     */
    private KanniThrhldPublishBO kanBO = null;

    /**
     * 排他制御に使用するロックです。
     */
    private static final Object LOCK = new Object();

    /**
     *  アラーム通知の画面表示情報リストです。
     */
    private ArrayList noticeInfoList = null;

    /**
     * 全てのアラーム通知情報を格納するマップです。
     */
    private Map noticeInfoMap = new HashMap();

    /**
     * 優先されるキーのコードです。
     */
    private String[] priorityCode = new String[]{"通知日時", "県域", "サービスセンタ", "ビル", "フロア",
            "設備（機器品名ＣＤ）", "設備（設備名個別）", "号器", "警報種別", "警報内容"};

    /**
     * 優先されるキーの昇順・降順条件です。
     */
    private boolean[] priorityOrder = new boolean[]{true, true, true, true, true, true, true, true, true, true};

    /**
     * 優先されるキーのコードです。
     */
    private String[] priorityCode0 = new String[]{"受信日時"};

    /**
     * 優先されるキーの昇順・降順条件です。
     */
    private boolean[] priorityOrder0 = new boolean[]{true};



    /**
     * このクラスの唯一のインスタンスです。
     */
    private static NoticeInfoManage instance = null;

    /**
     * アラーム通知画面表示チャネルです。
     */
    private static NoticeInfoChannel channel = null;

    /**
     * アラーム通知受信システム日時です。
     */
    private Date systemTime = null;

    /**
     * <p>[概 要] 唯一のインスタンスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return AlarmNoticeInfoManage
     */
    public static synchronized NoticeInfoManage getInstance() {

        if (instance == null) {
            instance = new NoticeInfoManage();
        }

        return instance;
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private NoticeInfoManage() {
        super();
        //初期化
        initialize();
    }

    /**
     * <p>[概 要] 初期処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {

        channel = new NoticeInfoChannel(1);
        channel.startWorkers();

    }

    /**
     * <p>[概 要] アラーム通知画面の画面間パラメータです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newICsMessage 画面間パラメータ
     */
     public void receiveParameter(ICsMessage newICsMessage) {

         if (MHH.isDebug()) {
             MHH.debug("アラーム通知画面データ追加");
         }
         if (newICsMessage instanceof NoticeInfoPublishBO) {
             //アラーム通知電文場合
             alarmBO = (NoticeInfoPublishBO)newICsMessage;
             // 警報内容リスト
             int len = alarmBO.getNoticeInfoPublishList().size();
             if (len > 0) {
                 // 警報情報並び替え処理
                 Collections.sort(alarmBO.getNoticeInfoPublishList(),
                         new NoticeInfoDataSorter(priorityCode, priorityOrder, true));
             }
         }
         // CW32-0441SI 追加行
         boolean putRequestFlg = false;

         synchronized (LOCK) {
             // 電文MAPキー
             String noticeInfoId = null;
             if (NoticeInfoCL.getInstance().getSystemTrblFlg() == 0) {
                 systemTime = new Date();
                 if (newICsMessage instanceof NoticeInfoPublishBO) {

                     // アラームＩＤ編集ＭＡＰのキー使う為
                     noticeInfoId = "A" + String.valueOf(alarmBO.getAlarmID());
                     // アラームＩＤ対してアラーム情報
                     comInfo = (NoticeKnniCommonInfo)noticeInfoMap.get(noticeInfoId);
                     if (comInfo != null) {
                         // 存在するアラーム通知情報
                         // アラーム名称
                         comInfo.setNoticeInfoNm(alarmBO.getAlarmNM());
                         // 連絡先
                         comInfo.setcontactTo(alarmBO.getContactSaki());
                         // 通知内容
                         comInfo.setInfoContent(alarmBO.getNotifyContents());

                     } else {
                         // アラーム通知情報格納リストに情報がない場合、また新電文のアラームＩＤが存在しない場合
                         // 画面間パラメータ
                         comInfo = new NoticeKnniCommonInfo();
                         //アラーム通知／簡易しきい値判定フラグ"を"1"に設定
                         comInfo.setNoticeInfoFlg(1);
                         // アラーム通知西OPC識別CD
                         comInfo.setOpcCd(alarmBO.getOpcSbtCd());
                         // アラームＩＤ
                         comInfo.setNoticeInfoId(alarmBO.getAlarmID());
                         // アラーム名称
                         comInfo.setNoticeInfoNm(alarmBO.getAlarmNM());
                         // 通知時間
                         comInfo.setInfoTime(alarmBO.getNoticeTime());
                         // 連絡先
                         comInfo.setcontactTo(alarmBO.getContactSaki());
                         // 通知内容
                         comInfo.setInfoContent(alarmBO.getNotifyContents());
                         // 受信日時
                         comInfo.setSystemTime(systemTime);
                         // アラーム通知電文MAPに設定
                         this.noticeInfoMap.put(noticeInfoId, comInfo);
                      }
                     // 警報内容リストを設定
                     for (int i = 0; i < alarmBO.getNoticeInfoPublishList().size(); i++) {
                         detailBo = (NoticeInfoPublishListBO)alarmBO.getNoticeInfoPublishList().get(i);
                         comInfo.getKeihouList().add(new KeihoOfAlarm(detailBo));
                    }

                 } else if (newICsMessage instanceof KanniThrhldPublishBO) {
                     //簡易しきい値通知電文／簡易しきい値終了通知電文
                     kanBO = (KanniThrhldPublishBO)newICsMessage;
                     // アラームＩＤ編集ＭＡＰのキー使う為
                     SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmssSSS");
                     String curentTime = sdf.format(systemTime);
                     noticeInfoId = "K" + String.valueOf(kanBO.getKanniShikiiId() + curentTime);
                     // 画面間パラメータ
                     comInfo = new NoticeKnniCommonInfo();
                     // ＭＡＰのキーを設定
                     comInfo.setMapKey(noticeInfoId);
                     // アラーム通知／簡易しきい値判定フラグ"を設定
                     if (kanBO.getKanniThrhldNoticeKind() == KanniThrhldNoticeKindConstants.DVAT_NOTICE) {
                         // 簡易しきい値通知
                         comInfo.setNoticeInfoFlg(2);
                     } else {
                         // 簡易しきい値終了通知
                         comInfo.setNoticeInfoFlg(3);
                     }
                     // 簡易しきい値通知西OPC識別CD
                     comInfo.setOpcCd(kanBO.getOpcSbtCd());
                     // 簡易しきい値ＩＤ
                     comInfo.setNoticeInfoId(kanBO.getKanniShikiiId());
                     // 簡易しきい値名称
                     comInfo.setNoticeInfoNm(kanBO.getKanniShikiiNm());
                     // 通知時間
                     comInfo.setInfoTime(kanBO.getNoticeDate());
                     // 連絡先
                     comInfo.setcontactTo(kanBO.getRenrakuNm());
                     // 通知内容
                     comInfo.setInfoContent(kanBO.getTuchiNm());
                     // 受信日時
                     comInfo.setSystemTime(systemTime);
                     // 簡易しきい値内容リスト
                     comInfo.getKeihouList().add(new KnniThrhldOfAlarm(kanBO));
                     // アラーム通知電文MAPに設定
                     this.noticeInfoMap.put(noticeInfoId, comInfo);
                 }
                 // CW32-0441SI 変更開始
                 // 画面表示要求処理
                 //NoticeInfoRequest request = new NoticeInfoRequest(NoticeInfoRequest.RECIVE_DISP);
                 //channel.putRequest(request);
                 putRequestFlg = true;
                 // CW32-0441SI 変更終了
             }
         }
         // CW32-0441SI 追加開始
         // 画面表示要求処理
         if (putRequestFlg) {
             NoticeInfoRequest request = new NoticeInfoRequest(NoticeInfoRequest.RECIVE_DISP);
             channel.putRequest(request);
         }
         // CW32-0441SI 追加終了

     }

     /**
      * <p>[概 要] アラーム ID /簡易しきい値ＩＤをキーに全てのアラーム通知情報を格納するマップよりアラーム通知情報を返します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param noticeInfoId ビル ID
      * @return アラーム通知情報情報
      */
     private NoticeKnniCommonInfo getNoticeInfo(String noticeInfoId) {

         return (NoticeKnniCommonInfo) this.noticeInfoMap.get(noticeInfoId);
     }

     /**
      * <p>[概 要] アラーム通知情報のディープコピーを返します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 新規インスタンスを生成するため、ディープコピーが必要時以外は利用しないこと</p>
      * @return アラーム通知情報
      */
     public List getNoticeInfoList() {
        if (MHH.isDebug()) {
            MHH.debug("getNoticeInfoListロック前");
        }
         synchronized (LOCK) {
            if (MHH.isDebug()) {
                MHH.debug("getNoticeInfoListロック後");
            }
             // 全てのアラーム通知情報を格納するリスト
             noticeInfoList = new ArrayList();
             List tempList = new ArrayList();
             Set s = noticeInfoMap.keySet();
             // 全てのアラーム通知情報を格納するマップキーの反復子を設定
             Iterator i = s.iterator();
             while (i.hasNext()) {
                 String infoId = (String) i.next();
                 tempList.add(getNoticeInfo(infoId));
             }
             int len = tempList.size();
             if (len > 0) {
                 // 受信日時によって、並び替え処理
                 Collections.sort(tempList,
                         new NoticeInfoDataSorter(priorityCode0, priorityOrder0, false));
                 for (int j = 0; j < len; j++) {
                     // アラーム通知情報をコピー
                     noticeInfoList.add(new NoticeKnniCommonInfo((NoticeKnniCommonInfo)tempList.get(j)));
                 }
                 // 最初アラーム通知情報の警報リストサイズを取得
                 int keiholen = ((NoticeKnniCommonInfo)tempList.get(0)).getKeihouList().size();
                 // 最初アラーム通知情報警報リストの種別を取得
                 int type = ((NoticeKnniCommonInfo)tempList.get(0)).getNoticeInfoFlg();
                 // 最初アラーム通知情報警報リストを取得
                 List listKeiho = ((NoticeKnniCommonInfo)tempList.get(0)).getKeihouList();
                 if (keiholen > 0) {
                     // 警報場合
                     if (type == 1) {
                         for (int j = 0; j < keiholen; j++) {
                              // 警報情報をコピー
                              ((NoticeKnniCommonInfo)noticeInfoList.get(0)).getKeihouList().add(
                                      new KeihoOfAlarm((KeihoOfAlarm)listKeiho.get(j)));
                          }
                     } else {
                         // 簡易しきい値場合
                         for (int j = 0; j < keiholen; j++) {
                             // 簡易しきい値情報をコピー
                             ((NoticeKnniCommonInfo)noticeInfoList.get(0)).getKeihouList().add(
                                     new KnniThrhldOfAlarm((KnniThrhldOfAlarm)listKeiho.get(j)));
                         }
                     }
                 }
             }
             return noticeInfoList;
         }
     }

     /**
      * <p>[概 要] アラーム通知情報を削除。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
     * @param resNoticeInfoID  アラーム通知画面から確認情報ＩＤ
      */
    public  void delConfirmNoticeInfo(String resNoticeInfoID) {
        if (MHH.isDebug()) {
            MHH.debug("アラーム通知画面データ削除");
        }
        synchronized (LOCK) {
            noticeInfoMap.remove(resNoticeInfoID);
        }
     }

    /**
     * <p>[概 要] 画面表示要求処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
   public  void putConfirmRequest() {
       // CW32-0441SI 修正開始
       //synchronized (LOCK) {
       //    NoticeInfoRequest request = new NoticeInfoRequest(NoticeInfoRequest.CONFIRM_DISP);
       //    channel.putRequest(request);
       //}
       NoticeInfoRequest request = new NoticeInfoRequest(NoticeInfoRequest.CONFIRM_DISP);
       channel.putRequest(request);
       // CW32-0441SI 修正終了

    }

   /**
    * <p>[概 要] アラーム通知情報クリア。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    */
  public  void clearNoticeInfo() {
      if (MHH.isDebug()) {
          MHH.debug("アラーム通知データクリア");
      }
      synchronized (LOCK) {
          noticeInfoMap.clear();
      }
   }
}

/*
 * $Log: NoticeInfoManage.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */