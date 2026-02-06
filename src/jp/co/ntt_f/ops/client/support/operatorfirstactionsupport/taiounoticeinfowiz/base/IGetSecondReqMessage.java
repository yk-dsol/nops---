package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.taiounoticeinfowiz.base;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComComboListGetReqBO;

/**
 * <p>[概 要] 複数のリクエストの処理で二番目のリクエストメッセジーです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2008/2/18 v3_2-35 新規</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/2/18 尹 星晋 初版
 */

public interface IGetSecondReqMessage {

    /**
     * <p>[概 要] 現用チェックが終わってよりサバにコンボ・一覧リストを要求します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResMessage　コピーの基になるメッセージ
     * @return listGetReqBO コンボ・一覧リスト取得要求BO
     */
    public OpeFstActSptComComboListGetReqBO getSecondReqMessage(AbstractCsMessage newResMessage);
}

/*
 * $Log: IGetSecondReqMessage.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
