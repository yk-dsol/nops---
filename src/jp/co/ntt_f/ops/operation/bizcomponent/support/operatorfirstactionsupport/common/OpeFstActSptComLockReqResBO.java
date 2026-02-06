package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.common;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] ロック要求/結果（共通）BOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/21 富永　賢士 初版
 */
public class OpeFstActSptComLockReqResBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptComLockReqResBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";
    /**
     * ロック対象ＩＤです。
     */
    private long lockId = NullValueConstants.LONG_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeFstActSptComLockReqResBO() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage コピー元のメッセージ
     */
    public OpeFstActSptComLockReqResBO(AbstractCsMessage requestMessage) {
        super(requestMessage);

    }
    /**
     * <p>[概 要] ロック対象ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ロック対象ＩＤ
     */
    public long getLockId() {
        return lockId;
    }
    /**
     * <p>[概 要] ロック対象ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLockId ロック対象ＩＤ
     */
    public void setLockId(long newLockId) {
        this.lockId = newLockId;
    }
}

/*
 * $Log: OpeFstActSptComLockReqResBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
