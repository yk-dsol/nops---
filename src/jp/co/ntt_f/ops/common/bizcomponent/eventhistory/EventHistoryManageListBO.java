package jp.co.ntt_f.ops.common.bizcomponent.eventhistory;

import java.util.List;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 操作履歴登録パラメータ(一括登録)クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田尻 秀信
 */
public final class EventHistoryManageListBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventHistoryManageListBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 操作履歴登録パラメータのリストです。
     */
    private List eventHistoryManageBoList = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EventHistoryManageListBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 引数に指定されたメッセージの共通フィールドの内容を全てコピーします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage コピー元のメッセージ
     */
    public EventHistoryManageListBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 操作履歴登録パラメータのリストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 操作履歴登録パラメータのリスト
     */
    public List getEventHistoryManageBoList() {
        return eventHistoryManageBoList;
    }

    /**
     * <p>[概 要] 操作履歴登録パラメータのリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEventHistoryManageBoList 操作履歴登録パラメータのリスト
     */
    public void setEventHistoryManageBoList(List newEventHistoryManageBoList) {
        eventHistoryManageBoList = newEventHistoryManageBoList;
    }
}

/*
 * $Log: EventHistoryManageListBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
