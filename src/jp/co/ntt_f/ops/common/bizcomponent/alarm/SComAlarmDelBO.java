package jp.co.ntt_f.ops.common.bizcomponent.alarm;

import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;

/**
 * <p>[概 要] アラーム設定一覧削除機能のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/08/14 CWK2-0030 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 李 昭連 初版
 * @author 2006/08/14 山口 優   CWK2-0030 MA 対応
 */
public class SComAlarmDelBO extends AbstractSupportRequestMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComAlarmDelBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * アラーム設定IDです。
     */
    private long almId = NullValueConstants.LONG_NULL;

    /**
     * アラーム設定IDリストです。
     */
    private List almIdList = null;

    // CWK2-0030 MA 追加開始
    /**
     * アラーム設定削除情報です。
     */
    private SComAlarmDelInfoBO alarmDelInfo = null;

    /**
     * アラーム設定削除情報リストです。
     */
    private List alarmDelInfoList = null;
    // CWK2-0030 MA 追加終了

    /**
     * 処理件数です。
     */
    private int resultCount = 0;

    // CWK2-0030 MA 追加開始
    /**
     * 削除したアラーム設定情報のリストです。
     */
    private List resultDelList = null;
    // CWK2-0030 MA 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SComAlarmDelBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public SComAlarmDelBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] アラーム設定IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlmId アラーム設定ID
     */
    public void setAlmId(long newAlmId) {
        almId =  newAlmId;
    }

    /**
     * <p>[概 要] アラーム設定IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム設定ID
     */
    public long getAlmId() {
        return almId;
    }

    /**
     * <p>[概 要] アラーム設定IDリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlmIdList アラーム設定IDリスト
     */
    public void setAlmIdList(List newAlmIdList) {
        almIdList =  newAlmIdList;
    }

    /**
     * <p>[概 要] アラーム設定IDリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム設定IDリスト
     */
    public List getAlmIdList() {
        return almIdList;
    }

    // CWK2-0030 MA 追加開始
    /**
     * <p>[概 要] アラーム削除情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0030 MA 対応により追加。</p>
     * @param newAlarmDelInfo アラーム削除情報
     */
    public void setAlarmDelInfo(SComAlarmDelInfoBO newAlarmDelInfo) {
        alarmDelInfo =  newAlarmDelInfo;
    }

    /**
     * <p>[概 要] アラーム削除情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0030 MA 対応により追加。</p>
     * @return アラーム削除情報
     */
    public SComAlarmDelInfoBO getAlarmDelInfo() {
        return alarmDelInfo;
    }

    /**
     * <p>[概 要] アラーム削除情報リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0030 MA 対応により追加。</p>
     * @param newAlarmDelInfoList アラーム削除情報リスト
     */
    public void setAlarmDelInfoList(List newAlarmDelInfoList) {
        alarmDelInfoList =  newAlarmDelInfoList;
    }

    /**
     * <p>[概 要] アラーム削除情報リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0030 MA 対応により追加。</p>
     * @return アラーム削除情報リスト
     */
    public List getAlarmDelInfoList() {
        return alarmDelInfoList;
    }
    // CWK2-0030 MA 追加終了

    /**
     * <p>[概 要] 処理件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResultCount 処理件数
     */
    public void setResultCount(int newResultCount) {
        resultCount = newResultCount;
    }

    /**
     * <p>[概 要] 処理件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理件数
     */
    public int getResultCount() {
        return resultCount;
    }

    // CWK2-0030 MA 追加開始
    /**
     * <p>[概 要] 処理件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResultDelList 処理件数
     */
    public void setResultDelList(List newResultDelList) {
        resultDelList = newResultDelList;
    }

    /**
     * <p>[概 要] 処理件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理件数
     */
    public List getResultDelList() {
        return resultDelList;
    }
    // CWK2-0030 MA 追加終了

}

/*
 * $Log: SComAlarmDelBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
