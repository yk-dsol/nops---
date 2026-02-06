package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

//CWK2-0011SP 削除開始
//import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//CWK2-0011SP 削除終了
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 運転状態取得開始要求処理パラメータ（応答）です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/04/10 伊藤 正顕 CWK2-0011 SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 * @author 2006/04/10 伊藤 正顕 CWK2-0011 SP 故障対応
 */
public final class ReplyMACSAirconOpeStatGetStartReqParamBO
        extends AbstractMACSAirconRemoteCtrlComponentReplyParamBO
        implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReplyMACSAirconOpeStatGetStartReqParamBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * コンテキストから応答パラメータを取得するためのキーです。
     */
    public static final String PARAM_KEY = "REPLY_MACS_AIRCON_OPE_STAT_GET_START_REQ_BO";

    //CWK2-0011SP 削除開始
//  /**
//   * 運転状態グループIDです。
//   */
//  private long untngId = NullValueConstants.LONG_NULL;
//
//  /**
//   * 要求管理IDです。
//   */
//  private long youkyukId = NullValueConstants.LONG_NULL;
    //CWK2-0011SP 削除終了


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ReplyMACSAirconOpeStatGetStartReqParamBO() {
        super();
    }

    //CWK2-0011SP 削除開始
//  /**
//   * <p>[概 要] 運転状態グループIDを返します。</p>
//   * <p>[詳 細] 特にありません。</p>
//   * <p>[備 考] 特にありません。</p>
//   * @return 運転状態グループID
//   */
//  public long getUntngId() {
//      return untngId;
//  }
//
//  /**
//   * <p>[概 要] 運転状態グループIDを設定します。</p>
//   * <p>[詳 細] 特にありません。</p>
//   * <p>[備 考] 特にありません。</p>
//   * @param newUntngId 運転状態グループID
//   */
//  public void setUntngId(long newUntngId) {
//      untngId = newUntngId;
//  }
//
//  /**
//   * <p>[概 要] 要求管理IDを返します。</p>
//   * <p>[詳 細] 特にありません。</p>
//   * <p>[備 考] 特にありません。</p>
//   * @return 要求管理ID
//   */
//  public long getYoukyukId() {
//      return youkyukId;
//  }
//
//  /**
//   * <p>[概 要] 要求管理IDを設定します。</p>
//   * <p>[詳 細] 特にありません。</p>
//   * <p>[備 考] 特にありません。</p>
//   * @param newYoukyukId 要求管理ID
//   */
//  public void setYoukyukId(long newYoukyukId) {
//      youkyukId = newYoukyukId;
//  }
    //CWK2-0011SP 削除終了

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        //CWK2-0011SP 削除開始
//      sb.append(", untngId = ");
//      sb.append(untngId);
//      sb.append(", youkyukId = ");
//      sb.append(youkyukId);
        //CWK2-0011SP 削除終了

        return sb.toString();

    }
}
/*
 * $Log: ReplyMACSAirconOpeStatGetStartReqParamBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
