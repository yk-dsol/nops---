package jp.co.ntt_f.ops.client.support.support.supportcontact.sendfile;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 連絡系関連ファイル画面遷移パラメータ情報を表現します。</p>
 * <p>[詳 細] 画面間の遷移パラメータ受け渡しを実装する場合に使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/05/23 CWK2-0022 FC、CWK2-0023 FC  対応により追加。
 *            2006/06/05 CWK2-0310 SI4対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 森 美也子 初版
 * @author 2006/06/05 和泉 龍 CWK2-0310 SI4 関連ファイル上限値対応
 */
public class RelatedFileCP {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RelatedFileCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能名に画面名を設定します。
     */
    private static final String FUNCTION_NAME = "連絡系関連ファイル画面間パラメータ";

    /**
     * 対応番号です。
     */
    private String taiouNo;

    /**
     * ブロック支店名称です。
     */
    private String sitenNm;

    /**
     * 県域支店名称です。
     */
    private String eigyoNm;

    /**
     * サービスセンタ名称です。
     */
    private String scNm;

    /**
     * ビル名称です。
     */
    private String billNm;

    /**
     * 設置フロア名称です。
     */
    private String floorNm;

    /**
     * 対応装置名称（監視装置名称（共有））です。
     */
    private String taiouSotNm;

    /**
     * 監視装置名称(個別)です。
     */
    private String sotNm2;

    /**
     * 号器です。
     */
    private int goki = NullValueConstants.INT_NULL;

    /**
     * 追加ファイル（ファイル名）です。
     */
    private String[] tempFileName = null;

    /**
     * 追加ファイルリスト（ファイル名）です。
     */
    private String[] tempFilePath = null;

    // CWK2-0310 SI4 追加開始
    /**
     * XSLTファイル名です。
     */
    private String xsltFile = null;

    /**
     * 東西端末区分です。
     */
    private int opcKbn;
    // CWK2-0310 SI4 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RelatedFileCP() {
        super();
    }

    /**
     * <p>[概 要] 対応番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応番号
     */
    public String getTaiouNo() {
        return taiouNo;
    }

    /**
     * <p>[概 要] 対応番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouNo 対応番号
     */
    public void setTaiouNo(String newTaiouNo) {
        taiouNo = newTaiouNo;
    }

    /**
     * <p>[概 要] ブロック支店名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店名称
     */
    public String getSitenNm() {
        return sitenNm;
    }

    /**
     * <p>[概 要] ブロック支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenNm ブロック支店名称
     */
    public void setSitenNm(String newSitenNm) {
        sitenNm = newSitenNm;
    }

    /**
     * <p>[概 要] 県域支店名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店名称
     */
    public String getEigyoNm() {
        return eigyoNm;
    }

    /**
     * <p>[概 要] 県域支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoNm 県域支店名称
     */
    public void setEigyoNm(String newEigyoNm) {
        eigyoNm = newEigyoNm;
    }

    /**
     * <p>[概 要] サービスセンタ名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ名称
     */
    public String getScNm() {
        return scNm;
    }

    /**
     * <p>[概 要] サービスセンタ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScNm サービスセンタ名称
     */
    public void setScNm(String newScNm) {
        scNm = newScNm;
    }

    /**
     * <p>[概 要] ビル名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称
     */
    public String getBillNm() {
        return billNm;
    }

    /**
     * <p>[概 要] ビル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillNm ビル名称
     */
    public void setBillNm(String newBillNm) {
        billNm = newBillNm;
    }

    /**
     * <p>[概 要] 設置フロア名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロア名称
     */
    public String getFloorNm() {
        return floorNm;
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
     * <p>[概 要] 対応装置名称（監視装置名称（共有））を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応装置名称
     */
    public String getTaiouSotNm() {
        return taiouSotNm;
    }

    /**
     * <p>[概 要] 対応装置名称（監視装置名称（共有））を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouSotNm 対応装置名称
     */
    public void setTaiouSotNm(String newTaiouSotNm) {
        taiouSotNm = newTaiouSotNm;
    }

    /**
     * <p>[概 要] 監視装置名称(個別)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称(個別)
     */
    public String getSotNm2() {
        return sotNm2;
    }

    /**
     * <p>[概 要] 監視装置名称(個別)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotNm2 監視装置名称(個別)
     */
    public void setSotNm2(String newSotNm2) {
        sotNm2 = newSotNm2;
    }

    /**
     * <p>[概 要] 号器を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 号器
     */
    public int getGoki() {
        return goki;
    }

    /**
     * <p>[概 要] 号器を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGoki 号器
     */
    public void setGoki(int newGoki) {
        goki = newGoki;
    }

    /**
     * <p>[概 要] 追加ファイル（ファイル名）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 追加ファイル（ファイル名）
     */
    public String[] getTempFileName() {
        return tempFileName;
    }

    /**
     * <p>[概 要] 追加ファイル（ファイル名）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTempFileName 追加ファイル（ファイル名）
     */
    public void setTempFileName(String[] newTempFileName) {
        tempFileName = newTempFileName;
    }

    /**
     * <p>[概 要] 追加ファイルリスト（ファイル名）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 追加ファイルリスト（ファイル名）
     */
    public String[] getTempFilePath() {
        return tempFilePath;
    }

    /**
     * <p>[概 要] 追加ファイルリスト（ファイル名）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTempFilePath 追加ファイルリスト（ファイル名）
     */
    public void setTempFilePath(String[] newTempFilePath) {
        tempFilePath = newTempFilePath;
    }

    /**
     * <p>[概 要] xsltファイル名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0310 SI4 対応により追加。</p>
     * @return xsltファイル名
     */
    public String getXsltFile() {
        return xsltFile;
    }

    /**
     * <p>[概 要] xsltファイル名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0310 SI4 対応により追加。</p>
     * @param file xsltファイル名
     */
    public void setXsltFile(String file) {
        this.xsltFile = file;
    }

    /**
     * <p>[概 要] 東西端末区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0310 SI4 対応により追加。</p>
     * @return 東西端末区分
     */
    public int getOpcKbn() {
        return opcKbn;
    }

    /**
     * <p>[概 要] 東西端末区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0310 SI4 対応により追加。</p>
     * @param opcKbn 東西端末区分
     */
    public void setOpcKbn(int opcKbn) {
        this.opcKbn = opcKbn;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", taiouNo = ");
        sb.append(taiouNo);
        sb.append(", sitenNm = ");
        sb.append(sitenNm);
        sb.append(", eigyoNm = ");
        sb.append(eigyoNm);
        sb.append(", scNm = ");
        sb.append(scNm);
        sb.append(", billNm = ");
        sb.append(billNm);
        sb.append(", floorNm = ");
        sb.append(floorNm);
        sb.append(", taiouSotNm = ");
        sb.append(taiouSotNm);
        sb.append(", sotNm2 = ");
        sb.append(sotNm2);
        sb.append(", goki = ");
        sb.append(goki);
        sb.append(", tempFileName = ");
        if (tempFileName == null) {
            sb.append(tempFileName);
        } else {
            for (int i = 0; i < tempFileName.length; i++) {
                sb.append("[" + i + "]" + tempFileName[i] + "\n");
            }
        }
        sb.append(", tempFilePath = ");
        if (tempFilePath == null) {
            sb.append(tempFilePath);
        } else {
            for (int i = 0; i < tempFilePath.length; i++) {
                sb.append("[" + i + "]" + tempFilePath[i] + "\n");
            }
        }
        // CWK2-0310 SI4 追加開始
        sb.append(", xsltFile = ");
        sb.append(xsltFile);
        sb.append(", opcKbn = ");
        sb.append(opcKbn);
        // CWK2-0310 SI4 追加終了

        return sb.toString();

    }
}

/*
 * $Log: RelatedFileCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
