package jp.co.ntt_f.ops.message.cs.support.common;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 関連ファイル情報クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発
 */
public class SComRelatedFileInfoBO
        implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComRelatedFileInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 追加フラグです。
     */
    public static final String ADD_FLG = "A";

    /**
     * 削除フラグです。
     */
    public static final String DEL_FLG = "D";

    /**
     * 関連ファイルIDです。
     */
    private long taiouTenpRid = NullValueConstants.LONG_NULL;

    /**
     * 対応履歴IDです。
     */
    private long taiouRid = NullValueConstants.LONG_NULL;

    /**
     * 連絡･情報配信履歴IDです。
     */
    private long renHaisnSId = NullValueConstants.LONG_NULL;

    /**
     * 添付ファイル名です。
     */
    private String tempFileNm;

    /**
     * 添付ファイル内容です。
     */
    private byte[] tempFile;

    /**
     * 添付ファイルサイズです。
     */
    private long tempFileSize;

    /**
     * ファイルフルパスです。
     */
    private String tempFilePath;

    /**
     * 更新か削除かのフラグ
     */
    private String addDelFlg;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SComRelatedFileInfoBO() {
        super();
    }

    /**
     * <p>[概 要] 関連ファイルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 関連ファイルID
     */
    public long getTaiouTenpRid() {
        return taiouTenpRid;
    }

    /**
     * <p>[概 要] 関連ファイルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouTenpRid 関連ファイルID
     */
    public void setTaiouTenpRid(long newTaiouTenpRid) {
        taiouTenpRid = newTaiouTenpRid;
    }

    /**
     * <p>[概 要] 対応履歴IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応履歴ID
     */
    public long getTaiouRid() {
        return taiouRid;
    }

    /**
     * <p>[概 要] 対応履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouRid 対応履歴ID
     */
    public void setTaiouRid(long newTaiouRid) {
        taiouRid = newTaiouRid;
    }

    /**
     * <p>[概 要] 連絡･情報配信履歴IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡･情報配信履歴ID
     */
    public long getRenHaisnSId() {
        return renHaisnSId;
    }

    /**
     * <p>[概 要] 連絡･情報配信履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenHaisnSId 連絡･情報配信履歴ID
     */
    public void setRenHaisnSId(long newRenHaisnSId) {
        renHaisnSId = newRenHaisnSId;
    }

    /**
     * <p>[概 要] ファイル名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ファイル名称
     */
    public String getTempFileNm() {
        return tempFileNm;
    }

    /**
     * <p>[概 要] ファイル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTempFileNm ファイル名称
     */
    public void setTempFileNm(String newTempFileNm) {
        tempFileNm = newTempFileNm;
    }

    /**
     * <p>[概 要] 添付ファイルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 添付ファイル
     */
    public byte[] getTempFile() {
        return tempFile;
    }

    /**
     * <p>[概 要] 添付ファイルを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTempFile 添付ファイル
     */
    public void setTempFile(byte[] newTempFile) {
        tempFile = newTempFile;
    }

    /**
     * <p>[概 要] 添付ファイルサイズを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 添付ファイルサイズ
     */
    public long getTempFileSize() {
        return tempFileSize;
    }

    /**
     * <p>[概 要] 添付ファイルサイズを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTempFileSize 添付ファイルサイズ
     */
    public void setTempFileSize(long newTempFileSize) {
        tempFileSize = newTempFileSize;
    }

    /**
     * <p>[概 要] ファイルパスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ファイルパス
     */
    public String getTempFilePath() {
        return tempFilePath;
    }

    /**
     * <p>[概 要] ファイルパスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTempFilePath ファイルパス
     */
    public void setTempFilePath(String newTempFilePath) {
        tempFilePath = newTempFilePath;
    }

    /**
     * <p>[概 要] 更新・削除フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 更新・削除フラグ
     */
    public String getAddDelFlg() {
        return addDelFlg;
    }

    /**
     * <p>[概 要] 更新・削除フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAddDelFlg 更新・削除フラグ
     */
    public void setAddDelFlg(String newAddDelFlg) {
        addDelFlg = newAddDelFlg;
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
        sb.append(", taiouTenpRid = ");
        sb.append(taiouTenpRid);
        sb.append(", taiouRid = ");
        sb.append(taiouRid);
        sb.append(", renHaisnSId = ");
        sb.append(renHaisnSId);
        sb.append(", tempFileNm = ");
        sb.append(tempFileNm);
        sb.append(", tempFileSize = ");
        sb.append(tempFileSize);
        sb.append(", tempFilePath = ");
        sb.append(tempFilePath);
        sb.append(", addDelFlg = ");
        sb.append(addDelFlg);

        return sb.toString();

    }
}

/*
 * $Log: SComRelatedFileInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
