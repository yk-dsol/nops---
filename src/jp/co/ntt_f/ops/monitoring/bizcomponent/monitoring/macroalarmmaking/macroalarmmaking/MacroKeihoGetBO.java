package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.macroalarmmaking.macroalarmmaking;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.eis.node.group.GroundAlarmInfoBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] マクロ警報情報取得用のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 李 哲換 v3_2-35 新規
 */
final class MacroKeihoGetBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MacroKeihoGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * コンテキストにマッピングする際のキーです
     */
   public static final String MESSAGE_KEY = "MacroKeihoGetBO";

   /**
    * 警報情報（地気）グループです。
    */
   private GroundAlarmInfoBO groundAlarmInfoBO = new GroundAlarmInfoBO();

   /**
    * 資産管理会社CD(ビル)です。
    */
   private short sisnkaiBillCd = NullValueConstants.SHORT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MacroKeihoGetBO() {
        super();
    }
    /**
     * <p>[概 要] 警報情報（地気）グループを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return GroundAlarmInfoBO 警報情報（地気）グループ
     */
   public GroundAlarmInfoBO getGroundAlarmInfoBO() {
       return groundAlarmInfoBO;
       }
   /**
     * <p>[概 要] 警報情報（地気）グループを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGroundAlarmInfoBO 警報情報（地気）グループ
     */
   public void setGroundAlarmInfoBO(GroundAlarmInfoBO newGroundAlarmInfoBO) {
       this.groundAlarmInfoBO = newGroundAlarmInfoBO;
   }
    /**
     * <p>[概 要] 資産管理会社CD(ビル)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社CD(ビル)
    */
    public short getSisnkaiBillCd() {
          return sisnkaiBillCd;
    }

    /**
     * <p>[概 要] 資産管理会社CD(ビル)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiBillCd 資産管理会社CD(ビル)
     */
    public void setSisnkaiBillCd(short newSisnkaiBillCd) {
          this.sisnkaiBillCd = newSisnkaiBillCd;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append("groundAlarmInfoBO = ");
        sb.append(groundAlarmInfoBO.toString());
        sb.append(", sisnkaiBillCd = ");
        sb.append(sisnkaiBillCd);

        return sb.toString();
    }

}

/*
 * $Log: MacroKeihoGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

