package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

// CWK2-0142 FC 削除開始
//import jp.co.ntt_f.ops.common.constants.NullValueConstants;
// CWK2-0142 FC 削除終了
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 空調運転状態変更前チェック格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>[履 歴] 2006/05/03 CWK2-0142 FC 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 * @author 2006/05/03 梅崎 聡 CWK2-0142 FC 故障対応
 */
public final class AirconOpeStatChgBeforeBO
        implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AirconOpeStatChgBeforeBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    //--------------------------------------------------------------------------
    // CWK2-0142 FC 削除開始
//  /**
//   * 装置試験中フラグです。
//   */
//  private int sikenFlg = NullValueConstants.INT_NULL;
    // CWK2-0142 FC 削除終了


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AirconOpeStatChgBeforeBO() {
        super();
    }

    /**
     * <p>[概 要] 監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    // CWK2-0142 FC 削除開始
//  /**
//   * <p>[概 要] 装置試験中フラグを返します。</p>
//   * <p>[詳 細] 特にありません。</p>
//   * <p>[備 考] 特にありません。</p>
//   * @return 装置試験中フラグ
//   */
//  public int getSikenFlg() {
//      return sikenFlg;
//  }
//
//  /**
//   * <p>[概 要] 装置試験中フラグを設定します。</p>
//   * <p>[詳 細] 特にありません。</p>
//   * <p>[備 考] 特にありません。</p>
//   * @param newSikenFlg 装置試験中フラグ
//   */
//  public void setSikenFlg(int newSikenFlg) {
//      sikenFlg = newSikenFlg;
//  }
    // CWK2-0142 FC 削除終了

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        // CWK2-0142 FC 修正開始
//      sb.append(", sotiId = ");
//      sb.append(sotiId);
//      sb.append(", sikenFlg = ");
//      sb.append(sikenFlg);
        sb.append("sotiId = ");
        sb.append(sotiId);
        // CWK2-0142 FC 修正終了

        return sb.toString();

    }
}
/*
 * $Log: AirconOpeStatChgBeforeBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
