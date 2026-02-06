package jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorydisp.eventhistorydisp;

import java.util.ArrayList;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.message.cs.support.common.SComSupportBasicEntryBO;

/**
 * <p>[概 要] 対応履歴登録用のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田尻 秀信
 */
public class SupportInfoEntryChgBO extends SComSupportBasicEntryBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportInfoEntryChgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 電文ID です。
     */
    public static final String MESSAGE_ID = "BH0002";

    /**
     * 対応基本TBL登録･更新,対応履歴登録・更新用BOのリストです。
     */
    private ArrayList sComSupportBasicEntryBOList = null;

    /**
     * 対応履歴登録用のBOです。
     */
    private SComSupportBasicEntryBO sComSupportBasicEntryBO = null;

    /**
     * 登録成功件数です。
     */
    private int successCount;

    /**
     * 登録失敗件数です。
     */
    private int failureCount;

    /**
     * コンストラクタです。
     */
    public SupportInfoEntryChgBO() {
        super();
        setMessageId(MESSAGE_ID);
        sComSupportBasicEntryBOList = new ArrayList();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage  コピーの基になるメッセージ
     */
    public SupportInfoEntryChgBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
        setMessageId(MESSAGE_ID);
        sComSupportBasicEntryBOList = new ArrayList();
    }

    /**
     * <p>[概 要] 対応基本TBL登録･更新,対応履歴登録・更新用BOのリストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本TBL登録･更新,対応履歴登録・更新用BOのリスト
     */
    public ArrayList getSComSupportBasicEntryBOList() {
        return sComSupportBasicEntryBOList;
    }

    /**
     * <p>[概 要] 対応基本TBL登録･更新,対応履歴登録・更新用BOのリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSComSupportBasicEntryBOList 対応基本TBL登録･更新,対応履歴登録・更新用BOのリスト
     */
    public void setSComSupportBasicEntryBOList(
            ArrayList newSComSupportBasicEntryBOList) {
        sComSupportBasicEntryBOList = newSComSupportBasicEntryBOList;
    }

    /**
     * <p>[概 要] 対応履歴登録用のBOを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応履歴登録用のBO
     */
    public SComSupportBasicEntryBO getSComSupportBasicEntryBO() {
        return sComSupportBasicEntryBO;
    }

    /**
     * <p>[概 要] 対応履歴登録用のBOを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSComSupportBasicEntryBO 対応履歴登録用のBO
     */
    public void setSComSupportBasicEntryBO(
            SComSupportBasicEntryBO newSComSupportBasicEntryBO) {
        sComSupportBasicEntryBO = newSComSupportBasicEntryBO;
    }

    /**
     * <p>[概 要] 登録成功件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 登録成功件数
     */
    public int getSuccessCount() {
        return successCount;
    }

    /**
     * <p>[概 要] 登録成功件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSuccessCount 登録成功件数
     */
    public void setSuccessCount(int newSuccessCount) {
        successCount = newSuccessCount;
    }

    /**
     * <p>[概 要] 登録失敗件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 登録失敗件数
     */
    public int getFailureCount() {
        return failureCount;
    }

    /**
     * <p>[概 要] 登録失敗件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFailureCount 登録失敗件数
     */
    public void setFailureCount(int newFailureCount) {
        failureCount = newFailureCount;
    }
}

/*
 * $Log: SupportInfoEntryChgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
