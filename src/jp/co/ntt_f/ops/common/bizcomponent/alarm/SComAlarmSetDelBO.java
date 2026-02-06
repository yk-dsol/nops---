package jp.co.ntt_f.ops.common.bizcomponent.alarm;

import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] システムアラーム一覧の削除を行うビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 李 昭連
 */
public class SComAlarmSetDelBO extends AbstractSupportRequestMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComAlarmSetDelBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SComAlarmSetDelBO.class);

    /**
     * システムアラーム設定IDのキーです。
     */
    public static final String SYSALM_RID = "SYS_ALM_RID";

    /**
     * システムアラーム設定IDです。
     */
    private long sysAlmRid = NullValueConstants.LONG_NULL;

    /**
     * システムアラーム設定IDリストです。
     */
    private List sysAlmRidList = null;

    /**
     * 処理件数です。
     */
    private int resultCount = 0;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SComAlarmSetDelBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public SComAlarmSetDelBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] システムアラーム設定IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSysAlmRid システムアラーム設定ID
     */
    public void setSysAlmRid(long newSysAlmRid) {
        sysAlmRid =  newSysAlmRid;
    }

    /**
     * <p>[概 要] システムアラーム設定IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return システムアラーム設定ID
     */
    public long getSysAlmRid() {
        return sysAlmRid;
    }

    /**
     * <p>[概 要] システムアラーム設定IDリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return システムアラーム設定IDリスト
     */
    public  List getSysAlmRidList() {
        return sysAlmRidList;
    }

    /**
     * <p>[概 要] システムアラーム設定IDリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSysAlmRidList システムアラーム設定IDリスト
     */
    public void setSysAlmRidList(List newSysAlmRidList) {
        sysAlmRidList =  newSysAlmRidList;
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

    /**
     * <p>[概 要] 処理件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResultCount 処理件数
     */
    public void setResultCount(int newResultCount) {
        resultCount = newResultCount;
    }
}

/*
 * $Log: SComAlarmSetDelBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
