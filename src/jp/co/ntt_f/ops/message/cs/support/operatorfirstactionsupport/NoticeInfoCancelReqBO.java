package jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport;

import java.util.ArrayList;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] アラーム通知解除要求電文データクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/21 v3_2-35 新規</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/21 米谷 幸城 初版
 */
public final class NoticeInfoCancelReqBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NoticeInfoCancelReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 業務SV、端末間で使用するアラーム通知解除要求電文メッセージIDです。
     */
    public static final String MESSAGE_ID = "BM0801";

    /**
     * アラームIDです。
     */
    private long alarmId = NullValueConstants.LONG_NULL;

    /**
     * アラーム名称です。
     */
    private String alarmNm = null;

    /**
     * アラーム対象警報管理ID格納リストです。
     */
    private ArrayList alarmManageIdList = new ArrayList();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public NoticeInfoCancelReqBO() {
        super();
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage  コピーの基になるメッセージ
     */
    public NoticeInfoCancelReqBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] アラームIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラームID
     */
    public long getAlarmId() {
        return alarmId;
    }

    /**
     * <p>[概 要] アラームIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmId アラームID
     */
    public void setAlarmId(long newAlarmId) {
        this.alarmId = newAlarmId;
    }

    /**
     * <p>[概 要] アラーム対象警報管理ID格納リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム対象警報管理ID格納リスト
     */
    public ArrayList getAlarmManageIdList() {
        return alarmManageIdList;
    }

    /**
     * <p>[概 要] アラーム対象警報管理ID格納リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmManageIdList アラーム対象警報管理ID格納リスト
     */
    public void setAlarmManageIdList(ArrayList newAlarmManageIdList) {
        this.alarmManageIdList = newAlarmManageIdList;
    }

    /**
     * <p>[概 要] アラーム名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム名称
     */
    public String getAlarmNm() {
        return alarmNm;
    }

    /**
     * <p>[概 要] アラーム名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmNm アラーム名称
     */
    public void setAlarmNm(String newAlarmNm) {
        this.alarmNm = newAlarmNm;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer("");
        sb.append(super.toString());
        sb.append(",");
        sb.append("alarmId = [");
        sb.append(alarmId);
        sb.append("],");
        sb.append("alarmNm = [");
        sb.append(alarmNm);
        sb.append("],");
        sb.append("alarmManageIdList = [");
        for (int i = 0; i < alarmManageIdList.size(); i++) {
            if (i != 0) {
                sb.append(",");
            }
            sb.append("alarmManageId = [");
            sb.append(((Long)alarmManageIdList.get(i)).toString());
            sb.append("]");
        }
        return sb.toString();
    }

    /**
     * <p>[概 要] 簡易しきい値削除要求電文のディープコピーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易しきい値削除要求電文
     */
    public Object clone() {

        NoticeInfoCancelReqBO newBo = new NoticeInfoCancelReqBO(this);
        newBo.setAlarmId(this.alarmId);
        newBo.setAlarmNm(this.alarmNm);
        newBo.setAlarmManageIdList(this.alarmManageIdList);

        return newBo;
    }
}
