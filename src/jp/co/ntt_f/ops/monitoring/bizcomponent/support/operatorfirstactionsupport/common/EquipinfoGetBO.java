package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
* <p>[概 要] 装置情報取得情報ビジネスオブジェクトです。</p>
* <p>[詳 細] 特にありません。</p>
* <p>[備 考] 特にありません。</p>
* <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
* <p>[履 歴] 2007/12/28 v3_2-35 新規</p>
* <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
* <p>$Revision: 1.1.1.1 $</p>
* @author 2007/12/28 井堀 亮佑 初版
*/
public class EquipinfoGetBO implements IBusinessObject {

  /**
   * 履歴情報格納変数です。
   */
  private static final String rcsid = "$Id: EquipinfoGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

  /**
   * 監視装置ＩＤです。
   */
  private String sotiId = null;

  /**
   * 機器品名ＣＤです。
   */
  private long kikiCd = NullValueConstants.LONG_NULL;

  /**
   * 監視装置名称（共有）です。
   */
  private String sotinmKyoyu = null;

  /**
   * 監視装置名称（個別）です。
   */
  private String sotinmKobetu = null;

  /**
   * 号器です。
   */
  private String sotiGoki = null;

  /**
   * 資産管理会社名称（装置）です。
   */
  private String sisannmSoti = null;

  /**
   * 設置フロアＣＤです。
   */
  private int floorCd = NullValueConstants.INT_NULL;

  /**
   * 設置フロア名称です。
   */
  private String floorNm = null;

  /**
   * 発生装置フラグです。
   */
  private int noticeInfoFlg = NullValueConstants.INT_NULL;

  /**
   * <p>[概 要] 装置ＩＤを取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return 装置ＩＤ
   */
  public String getSotiId() {
      return sotiId;
  }

  /**
   * <p>[概 要] 機器品名ＣＤを取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return 機器品名ＣＤ
   */
  public long getKikiCd() {
      return kikiCd;
  }

  /**
   * <p>[概 要] 監視装置名称（共有）を取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return 監視装置名称（共有）
   */
  public String getSotinmKyoyu() {
      return sotinmKyoyu;
  }

  /**
   * <p>[概 要] 監視装置名称（個別）を取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return 監視装置名称（個別）
   */
  public String getSotinmKobetu() {
      return sotinmKobetu;
  }

  /**
   * <p>[概 要] 号器を取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return 号器
   */
  public String getSotiGoki() {
      return sotiGoki;
  }

  /**
   * <p>[概 要] 資産管理会社名称（装置）を取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return 資産管理会社名称（装置）
   */
  public String getSisannmSoti() {
      return sisannmSoti;
  }

  /**
   * <p>[概 要] 設置フロアＣＤを取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return 設置フロアＣＤ
   */
  public int getFloorCd() {
      return floorCd;
  }

  /**
   * <p>[概 要] 設置フロア名称を取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return 設置フロア名称
   */
  public String getFloorNm() {
      return floorNm;
  }

  /**
   * <p>[概 要] 発生装置フラグを取得します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @return 発生装置フラグ
   */
  public int getNoticeInfoFlg() {
      return noticeInfoFlg;
  }

  /**
   * <p>[概 要] 装置ＩＤを設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newSotiId 装置ＩＤ
   */
  public void setSotiId(String newSotiId) {
      sotiId = newSotiId;
  }

  /**
   * <p>[概 要] 機器品名ＣＤを設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newKikiCd 機器品名ＣＤ
   */
  public void setKikiCd(long newKikiCd) {
      kikiCd = newKikiCd;
  }

  /**
   * <p>[概 要] 監視装置名称（共有）を設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newSotinmKyoyu 監視装置名称（共有）
   */
  public void setSotinmKyoyu(String newSotinmKyoyu) {
      sotinmKyoyu = newSotinmKyoyu;
  }

  /**
   * <p>[概 要] 監視装置名称（個別）を設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newSotinmKobetu 監視装置名称（個別）
   */
  public void setSotinmKobetu(String newSotinmKobetu) {
      sotinmKobetu = newSotinmKobetu;
  }

  /**
   * <p>[概 要] 号器を設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newSotiGoki 号器
   */
  public void setSotiGoki(String newSotiGoki) {
      sotiGoki = newSotiGoki;
  }

  /**
   * <p>[概 要] 資産管理会社名称（装置）を設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newSisannmSoti 資産管理会社名称（装置）
   */
  public void setSisannmSoti(String newSisannmSoti) {
      sisannmSoti = newSisannmSoti;
  }

  /**
   * <p>[概 要] 設置フロアＣＤを設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newFloorCd 設置フロアＣＤ
   */
  public void setFloorCd(int newFloorCd) {
      floorCd = newFloorCd;
  }

  /**
   * <p>[概 要] 設置フロア名称を設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newFloorNm 設置フロア名称
   */
  public void setFloorNm(String newFloorNm) {
      floorNm = newFloorNm;
  }

  /**
   * <p>[概 要] 発生装置フラグを設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param newNoticeInfoFlg 発生装置フラグ
   */
  public void setNoticeInfoFlg(int newNoticeInfoFlg) {
      noticeInfoFlg = newNoticeInfoFlg;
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
      sb.append(" sotiId = ");
      sb.append(sotiId);
      sb.append(", kikiCd = ");
      sb.append(kikiCd);
      sb.append(", sotinmKyoyu = ");
      sb.append(sotinmKyoyu);
      sb.append(", sotinmKobetu = ");
      sb.append(sotinmKobetu);
      sb.append(", sotiGoki = ");
      sb.append(sotiGoki);
      sb.append(", sisannmSoti = ");
      sb.append(sisannmSoti);
      sb.append(", floorCd = ");
      sb.append(floorCd);
      sb.append(", floorNm = ");
      sb.append(floorNm);
      sb.append(", noticeInfoFlg = ");
      sb.append(noticeInfoFlg);
      return sb.toString();
  }
}

/*
* $Log: EquipinfoGetBO.java,v $
* Revision 1.1.1.1  2017/04/26 10:02:11  cvs
*
*
*/
