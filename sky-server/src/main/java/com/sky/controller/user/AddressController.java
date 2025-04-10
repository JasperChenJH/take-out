package com.sky.controller.user;

import com.sky.entity.AddressBook;
import com.sky.result.Result;
import com.sky.service.AddressService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Delete;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/user/addressBook")
@RestController
@Api(tags = "C端-地址管理接口")
@Slf4j
public class AddressController {
    @Autowired
    private AddressService addressService;

    /**
     *  新增地址
     * @param addressBook
     * @return
     */
    @PostMapping
    @ApiOperation("新增地址")
    public Result add(@RequestBody AddressBook addressBook){
        log.info("新增地址{}",addressBook);
        addressService.add(addressBook);
        return Result.success();
    }
    /**
     *  查询地址
     * @return
     */
    @GetMapping("/list")
    @ApiOperation("查询地址")
    public Result<List<AddressBook>> list(){
        log.info("查询地址");
        List<AddressBook> list = addressService.list();
        return Result.success(list);
    }
    /**
     *  根据id查询地址
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    @ApiOperation("根据id查询地址")
    public Result<AddressBook> getById(@PathVariable Long id){
        log.info("根据id查询地址{}",id);
        AddressBook addressBook = addressService.getById(id);
        return Result.success(addressBook);
    }
    /**
     *  修改地址
     * @param addressBook
     * @return
     */
    @PutMapping
    @ApiOperation("修改地址")
    public Result update(@RequestBody AddressBook addressBook){
        log.info("修改地址{}",addressBook);
        addressService.update(addressBook);
        return Result.success();
    }
    /**
     *  设置默认地址
     * @param addressBook
     * @return
     */
    @PutMapping("/default")
    @ApiOperation("设置默认地址")
    public Result setDefault(@RequestBody AddressBook addressBook){
        log.info("设置默认地址{}",addressBook);
        addressService.setDefault(addressBook);
        return Result.success();
    }

    /**
     * 删除地址
     * @param id
     * @return
     */
    @DeleteMapping
    @ApiOperation("删除地址")
    public Result delete(Long id){
        log.info("删除地址{}",id);
        addressService.delete(id);
        return Result.success();
    }
    @GetMapping("/default")
    @ApiOperation("查询默认地址")
    public Result<AddressBook> getDefault(){
        log.info("查询默认地址");
        AddressBook addressBook = addressService.getDefault();
        if(addressBook == null){
            return Result.error("没有查询到默认地址");
        }
        return Result.success(addressBook);
    }

}
