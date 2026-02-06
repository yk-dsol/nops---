package jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 設定警報内容一覧リストです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/19 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/19 平山 剛士 初版
 */
public class OpeFstActSptComKeihouNaiyoListBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptComKeihouNaiyoListBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 有効性判定パターン１です。
     */
    public static final int YUKOCHKPTN_PTN1 = 1;
    /**
     * 有効性判定パターン２です。
     */
    public static final int YUKOCHKPTN_PTN2 = 2;
    /**
     * 有効性判定パターン３です。
     */
    public static final int YUKOCHKPTN_PTN3 = 3;
    /**
     * 有効性判定パターン４です。
     */
    public static final int YUKOCHKPTN_PTN4 = 4;

    /**
     * 警報種別CDです。
     */
    private int keihousbtCd = NullValueConstants.INT_NULL;
    /**
     * 警報内容CDです。
     */
    private int keihouCd = NullValueConstants.INT_NULL;
    /**
     * 警報識別CDです。
     */
    private int keihouSibtCd = NullValueConstants.INT_NULL;
    /**
     * 警報識別詳細CDです。
     */
    private int keihouSistCd = NullValueConstants.INT_NULL;
    /**
     * 警報名称です。
     */
    private String keihouNm = null;
    /**
     * 警報名称（検索用）です。
     */
    private String keihouNmSearch = null;
    /**
     * 現用フラグです。（true:現用　false:現用でない）
     */
    private boolean genyoFlg = true;
    /**
     * 有効性判定パターンです。（オペレータ初動サポート一覧BC-DAOのみ使用）
     */
    private int yukoChkPtn = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeFstActSptComKeihouNaiyoListBO() {
        super();
    }
    /**
     * <p>[概 要] 警報種別CDを返します。</p>
     * <p>[詳 細] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @return 警報種別CD
     */
    public int getKeihousbtCd() {
        return keihousbtCd;
    }
    /**
     * <p>[概 要] 警報種別CDを設定します。</p>
     * <p>[詳 細] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @param newKeihousbtCd 警報種別CD
     */
    public void setKeihousbtCd(int newKeihousbtCd) {
        this.keihousbtCd = newKeihousbtCd;
    }
    /**
     * <p>[概 要] 警報内容CDを返します。</p>
     * <p>[詳 細] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @return 警報内容CD
     */
    public int getKeihouCd() {
        return keihouCd;
    }
    /**
     * <p>[概 要] 警報内容CDを設定します。</p>
     * <p>[詳 細] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @param newKeihouCd 警報内容CD
     */
    public void setKeihouCd(int newKeihouCd) {
        this.keihouCd = newKeihouCd;
    }
    /**
     * <p>[概 要] 警報識別CDを返します。</p>
     * <p>[詳 細] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @return 警報識別CD
     */
    public int getKeihouSibtCd() {
        return keihouSibtCd;
    }
    /**
     * <p>[概 要] 警報識別CDを設定します。</p>
     * <p>[詳 細] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @param newKeihouSibtCd 警報識別CD
     */
    public void setKeihouSibtCd(int newKeihouSibtCd) {
        this.keihouSibtCd = newKeihouSibtCd;
    }
    /**
     * <p>[概 要] 警報識別詳細CDを返します。</p>
     * <p>[詳 細] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @return 警報識別詳細CD
     */
    public int getKeihouSistCd() {
        return keihouSistCd;
    }
    /**
     * <p>[概 要] 警報識別詳細CDを設定します。</p>
     * <p>[詳 細] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @param newKeihouSistCd 警報識別詳細CD
     */
    public void setKeihouSistCd(int newKeihouSistCd) {
        this.keihouSistCd = newKeihouSistCd;
    }
    /**
     * <p>[概 要] 警報名称を返します。</p>
     * <p>[詳 細] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @return 警報名称
     */
    public String getKeihouNm() {
        return keihouNm;
    }
    /**
     * <p>[概 要] 警報名称を設定します。</p>
     * <p>[詳 細] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @param newKeihouNm 警報名称
     */
    public void setKeihouNm(String newKeihouNm) {
        this.keihouNm = newKeihouNm;
    }
    /**
     * <p>[概 要] 警報名称（検索用）を返します。</p>
     * <p>[詳 細] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @return 警報名称（検索用）
     */
    public String getKeihouNmSearch() {
        return keihouNmSearch;
    }
    /**
     * <p>[概 要] 警報名称（検索用）を設定します。</p>
     * <p>[詳 細] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @param newKeihouNmSearch 警報名称（検索用）
     */
    public void setKeihouNmSearch(String newKeihouNmSearch) {
        this.keihouNmSearch = newKeihouNmSearch;
    }
    /**
     * <p>[概 要] 現用フラグを返します。</p>
     * <p>[詳 細] （true:現用　false:現用でない）</p>
     * <p>[備 考] 特にありません</p>
     * @return 現用フラグ
     */
    public boolean getGenyoFlg() {
        return genyoFlg;
    }
    /**
     * <p>[概 要] 現用フラグを設定します。</p>
     * <p>[詳 細] （true:現用　false:現用でない）</p>
     * <p>[備 考] 特にありません</p>
     * @param newGenyoFlg 現用フラグ
     */
    public void setGenyoFlg(boolean newGenyoFlg) {
        this.genyoFlg = newGenyoFlg;
    }
    /**
     * <p>[概 要] 有効性判定パターンを返します。</p>
     * <p>[詳 細] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @return 有効性判定パターン
     */
    public int getYukoChkPtn() {
        return yukoChkPtn;
    }
    /**
     * <p>[概 要] 有効性判定パターンを設定します。</p>
     * <p>[詳 細] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @param newYukoChkPtn 有効性判定パターン
     */
    public void setYukoChkPtn(int newYukoChkPtn) {
        this.yukoChkPtn = newYukoChkPtn;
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
        sb.append(", ");                                   //
        sb.append("keihousbtCd = ");                       //
        sb.append(keihousbtCd);                            // 警報種別CD
        sb.append(", ");                                   //
        sb.append("keihouCd = ");                          //
        sb.append(keihouCd);                               // 警報内容CD
        sb.append(", ");                                   //
        sb.append("keihouSibtCd = ");                      //
        sb.append(keihouSibtCd);                           // 警報識別CD
        sb.append(", ");                                   //
        sb.append("keihouSistCd = ");                      //
        sb.append(keihouSistCd);                           // 警報識別詳細CD
        sb.append(", ");                                   //
        sb.append("keihouNm = ");                          //
        sb.append(keihouNm);                               // 警報名称
        sb.append(", ");                                   //
        sb.append("keihouNmSearch = ");                    //
        sb.append(keihouNmSearch);                         // 警報名称（検索用）
        sb.append(", ");                                   //
        sb.append("genyoFlg = ");                          //
        sb.append(genyoFlg);                               // 現用フラグ
        sb.append(", ");                                   //
        sb.append("yukoChkPtn = ");                        //
        sb.append(yukoChkPtn);                             // 有効性判定パターン
        return sb.toString();
    }
}

/*
 * $Log: OpeFstActSptComKeihouNaiyoListBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
